package org.ecom.wallet.dto;

import lombok.Data;


@Data
public class ReserveResponse {
    private String reservationId;
    private String status; // RESERVED / FAILED
    private String message;
}