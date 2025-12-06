package org.ecom.wallet.dto;

import lombok.Data;
import java.math.BigDecimal;


@Data
public class ReserveRequest {
    private String walletId;
    private String userId;
    private BigDecimal amount;
    private String currency;
    private String paymentId; // idempotency
}