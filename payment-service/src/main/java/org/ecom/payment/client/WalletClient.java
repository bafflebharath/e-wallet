package org.ecom.payment.client;

import org.ecom.payment.dto.*;
import org.ecom.wallet.dto.ReserveRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class WalletClient {

    private final RestTemplate restTemplate;
    private static final String baseUrl = "http://localhost:8081/api/wallets";

    public WalletClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // -----------------------
    // RESERVE
    // -----------------------
    public WalletReserveResponse reserve(PaymentRequest request) {

        ReserveRequest reserve = new ReserveRequest();
        reserve.setWalletId(request.getWalletId());
        reserve.setUserId(request.getUserId());
        reserve.setAmount(request.getAmount());
        reserve.setCurrency(request.getCurrency());
        reserve.setPaymentId(request.getPaymentId());

        return restTemplate.postForObject(
                baseUrl + "/reserve",
                reserve,
                WalletReserveResponse.class
        );
    }

    // -----------------------
    // DEBIT
    // -----------------------
    public DebitResponse debit(String walletId, java.math.BigDecimal amount) {

        DebitRequest debit = new DebitRequest();
        debit.setWalletId(walletId);
        debit.setAmount(amount);

        return restTemplate.postForObject(
                baseUrl + "/debit",
                debit,
                DebitResponse.class
        );
    }
}
