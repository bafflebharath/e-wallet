package org.ecom.wallet.model;


import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.math.BigDecimal;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "@type") // Required for Spring Kafka 4.0
public record PaymentEvent(
        String paymentId,
        String walletId,
        String userId,
        BigDecimal amount,
        String currency,
        String status // e.g., COMPLETED, CANCELLED
) {}