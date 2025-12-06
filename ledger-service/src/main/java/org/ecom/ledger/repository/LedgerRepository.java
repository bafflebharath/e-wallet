package org.ecom.ledger.repository;

import org.ecom.ledger.model.LedgerRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LedgerRepository extends JpaRepository<LedgerRecord, String> {}
