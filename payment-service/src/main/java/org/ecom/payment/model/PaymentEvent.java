package org.ecom.payment.model;


import lombok.Data;
import java.math.BigDecimal;

@Data
public class PaymentEvent {
    private String walletId;
    private BigDecimal amount;
    private String paymentId;
    private String status; // COMPLETED, CANCELLED, FAILED
}