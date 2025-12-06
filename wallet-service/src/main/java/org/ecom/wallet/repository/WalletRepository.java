package org.ecom.wallet.repository;

import org.ecom.wallet.model.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WalletRepository extends JpaRepository<Wallet, String> {
    Wallet findByUserIdAndCurrency(String userId, String currency);
}