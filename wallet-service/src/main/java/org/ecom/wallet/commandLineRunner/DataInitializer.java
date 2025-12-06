package org.ecom.wallet.commandLineRunner;

import org.ecom.wallet.model.Wallet;
import org.ecom.wallet.repository.WalletRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {
    @Bean
    public CommandLineRunner dataInit(WalletRepository repo) {
        return args -> {
            Wallet w = new Wallet();
            w.setUserId("user-123");
            w.setCurrency("INR");
            w.setBalance(new java.math.BigDecimal("1000.00"));
            repo.save(w);
        };
    }
}
