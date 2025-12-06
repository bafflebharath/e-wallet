package org.ecom.payment.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class DebitResponse {
    private String status;
    private String message;
    private String walletId;
    private BigDecimal balance;
}
