package org.ecom.wallet.service;

import org.ecom.wallet.dto.DebitResponse;
import org.ecom.wallet.dto.ReserveRequest;
import org.ecom.wallet.dto.ReserveResponse;
import org.ecom.wallet.model.PaymentEvent;
import org.ecom.wallet.model.ReserveEvent;
import org.ecom.wallet.model.Wallet;
import org.ecom.wallet.repository.WalletRepository;
import org.ecom.wallet.utils.Attributes;
import org.springframework.context.annotation.Lazy;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.math.BigDecimal;
import java.util.UUID;


@Service
public class WalletService {


    private final WalletRepository walletRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    private final WalletService self;

    public WalletService(WalletRepository walletRepository, KafkaTemplate<String, Object> kafkaTemplate, @Lazy WalletService self) {
        this.walletRepository = walletRepository;
        this.kafkaTemplate = kafkaTemplate;
        this.self = self;
    }

    @Transactional
    public ReserveResponse reserve(ReserveRequest request) {
        ReserveResponse response = new ReserveResponse();
        Wallet wallet = walletRepository.findById(request.getWalletId()).orElse(null);
        if (wallet == null) {
            response.setStatus(Attributes.STATUS_FAILED);
            response.setMessage(Attributes.STATUS_WALLET_NOT_FOUND);
            return response;
        }
        if (!wallet.getCurrency().equalsIgnoreCase(request.getCurrency())) {
            response.setStatus(Attributes.STATUS_FAILED);
            response.setMessage(Attributes.STATUS_CURRENCY_MISMATCH);
            return response;
        }
        BigDecimal available = wallet.getBalance().subtract(wallet.getReserved());
        if (available.compareTo(request.getAmount()) < 0) {
            response.setStatus(Attributes.STATUS_FAILED);
            response.setMessage(Attributes.STATUS_INSUFFICIENT_BALANCE);
            return response;
        }
// reserve
        wallet.setReserved(wallet.getReserved().add(request.getAmount()));
        walletRepository.save(wallet);


        String reservationId = UUID.randomUUID().toString();
        response.setReservationId(reservationId);
        response.setStatus(Attributes.STATUS_RESERVED);
        response.setMessage(Attributes.STATUS_AMOUNT_RESERVED);


        // Create and send domain event (variables now defined)
        ReserveEvent event = new ReserveEvent(
                request.getWalletId(),
                request.getUserId(),
                request.getAmount(),
                request.getCurrency(),
                request.getPaymentId(),
                reservationId
        );
        kafkaTemplate.send("wallet.events", request.getPaymentId(), event);

        return response;
    }


    @Transactional
    public DebitResponse debit(String walletId, BigDecimal amount) {
        DebitResponse resp = new DebitResponse();
        Wallet wallet = walletRepository.findById(walletId).orElse(null);
        if (wallet == null) {
            resp.setStatus("FAILED");
            resp.setMessage("Wallet not found");
            return resp;
        }
        if (wallet.getReserved().compareTo(amount) < 0) {
            resp.setStatus("FAILED");
            resp.setMessage("Insufficient reserved balance");
            return resp;
        }

        wallet.setReserved(wallet.getReserved().subtract(amount));
        wallet.setBalance(wallet.getBalance().subtract(amount));
        walletRepository.save(wallet);

        resp.setStatus("DEBITED");
        resp.setMessage("Amount debited successfully");
        return resp;
    }

    @Transactional
    public boolean release(String walletId, BigDecimal amount) {
        Wallet wallet = walletRepository.findById(walletId).orElse(null);
        if (wallet == null || wallet.getReserved().compareTo(amount) < 0) return false;

        wallet.setReserved(wallet.getReserved().subtract(amount));
        walletRepository.save(wallet);

        // Optionally send event
        kafkaTemplate.send("wallet.events", walletId, "RELEASED " + amount);
        return true;
    }

    @Transactional
    public boolean refund(String walletId, BigDecimal amount) {
        Wallet wallet = walletRepository.findById(walletId).orElse(null);
        if (wallet == null) return false;

        wallet.setBalance(wallet.getBalance().add(amount));
        walletRepository.save(wallet);

        kafkaTemplate.send("ledger.events", walletId, amount);
        return true;
    }

    @KafkaListener(topics = "payment.events", groupId = "wallet-service")
    public void handlePaymentEvent(PaymentEvent event) {
        if ("COMPLETED".equals(event.status())) {
            self.debit(event.walletId(), event.amount());  // ✅ Goes through proxy
        } else if ("CANCELLED".equals(event.status())) {
            self.release(event.walletId(), event.amount());  // ✅ Goes through proxy
        }
    }
}