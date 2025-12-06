package org.ecom.payment.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class PaymentRequest {

    private String walletId;
    private String userId;
    private BigDecimal amount;
    private String currency;
    private String paymentId; // idempotency

    public PaymentRequest(String walletId,
                          String userId,
                          BigDecimal amount,
                          String currency,
                          String paymentId) {
        this.walletId = walletId;
        this.userId = userId;
        this.amount = amount;
        this.currency = currency;
        this.paymentId = paymentId;
    }

    // You can also add a no-args constructor if needed
    public PaymentRequest() {}
}
