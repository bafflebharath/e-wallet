package org.ecom.ledger.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "ledger")
@Data
public class LedgerRecord {

    @Id
    private String id = UUID.randomUUID().toString();

    private String walletId;

    @Column(precision = 19, scale = 4)
    private BigDecimal amount;

    private String type; // DEBIT, CREDIT, RELEASED

    private LocalDateTime timestamp = LocalDateTime.now();
}
