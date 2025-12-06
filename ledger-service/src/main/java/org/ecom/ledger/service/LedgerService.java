package org.ecom.ledger.service;

import org.ecom.ledger.model.LedgerRecord;
import org.ecom.ledger.repository.LedgerRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class LedgerService {

    private final LedgerRepository ledgerRepository;

    public LedgerService(LedgerRepository ledgerRepository) {
        this.ledgerRepository = ledgerRepository;
    }

    @KafkaListener(topics = "ledger.events", groupId = "ledger-service")
    public void handleLedgerEvent(Object obj) {
        // Assuming obj contains walletId and amount
        String walletId = ""; // extract from obj
        BigDecimal amount = BigDecimal.ZERO; // extract from obj
        String type = "DEBIT"; // or parse from obj

        LedgerRecord ledgerRecord = new LedgerRecord();
        ledgerRecord.setWalletId(walletId);
        ledgerRecord.setAmount(amount);
        ledgerRecord.setType(type);

        ledgerRepository.save(ledgerRecord);
    }
}
