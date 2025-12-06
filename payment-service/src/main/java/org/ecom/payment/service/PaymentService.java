package org.ecom.payment.service;

import org.ecom.payment.client.WalletClient;
import org.ecom.payment.dto.*;
import org.ecom.payment.model.PaymentEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class PaymentService {

    private final WalletClient walletClient;
    private final KafkaTemplate<String, PaymentEvent> kafkaTemplate;

    public PaymentService(WalletClient walletClient, KafkaTemplate<String, PaymentEvent> kafkaTemplate) {
        this.walletClient = walletClient;
        this.kafkaTemplate = kafkaTemplate;
    }

    public PaymentResponse processPayment(PaymentRequest request) {

        PaymentResponse response = new PaymentResponse();
        response.setPaymentId(request.getPaymentId());

        // ---- Step 1: Reserve amount in WalletService ----
        WalletReserveResponse reserveResponse = walletClient.reserve(request);

        boolean reserved = reserveResponse != null &&
                "RESERVED".equalsIgnoreCase(reserveResponse.getStatus());

        // ----- Prepare Payment Event to send to Kafka -----
        PaymentEvent event = new PaymentEvent();
        event.setWalletId(request.getWalletId());
        event.setAmount(request.getAmount());
        event.setPaymentId(request.getPaymentId());

        if (reserved) {
            // ---- Step 2: Debit confirmed ----
            walletClient.debit(request.getWalletId(), request.getAmount());

            event.setStatus("COMPLETED");
            response.setStatus("SUCCESS");
            response.setMessage("Payment successfully completed");
        } else {
            event.setStatus("FAILED");
            response.setStatus("FAILED");
            response.setMessage("Payment failed: insufficient balance or wallet error");
        }

        // ---- Step 3: Publish event to Kafka ----
        kafkaTemplate.send("payment.events", request.getPaymentId(), event);

        return response;
    }

}
