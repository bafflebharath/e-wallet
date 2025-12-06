package org.ecom.wallet.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.util.UUID;


@Entity
@Table(name = "wallet")
@Data
public class Wallet {
    @Id
    private String id = UUID.randomUUID().toString();


    private String userId;
    private String currency; // e.g. INR


    @Column(precision = 19, scale = 4)
    private BigDecimal balance = BigDecimal.ZERO;


    @Column(precision = 19, scale = 4)
    private BigDecimal reserved = BigDecimal.ZERO;


    private String status = "ACTIVE";
}