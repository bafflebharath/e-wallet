package org.ecom.payment.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class DebitRequest {
    private String walletId;
    private BigDecimal amount;
}
