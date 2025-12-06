package org.ecom.payment.dto;

import lombok.Data;

@Data
public class WalletReserveResponse {
    private String status;     // RESERVED | FAILED
    private String message;    // Optional message from wallet-service
}
