package org.ecom.wallet.controller;

import org.ecom.wallet.dto.DebitRequest;
import org.ecom.wallet.dto.DebitResponse;
import org.ecom.wallet.dto.ReserveRequest;
import org.ecom.wallet.dto.ReserveResponse;
import org.ecom.wallet.service.WalletService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/wallets")
public class WalletController {


    private final WalletService walletService;


    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @Operation(summary = "Reserve amount from wallet")
    @PostMapping("/reserve")
    public ResponseEntity<ReserveResponse> reserve(@RequestBody ReserveRequest request) {
        ReserveResponse resp = walletService.reserve(request);
        if ("RESERVED".equals(resp.getStatus())) return ResponseEntity.ok(resp);
        return ResponseEntity.badRequest().body(resp);
    }

    @Operation(summary = "Debit amount from wallet")
    @PostMapping("/debit")
    public ResponseEntity<DebitResponse> debit(@RequestBody DebitRequest request) {
        DebitResponse resp = walletService.debit(request.getWalletId(), request.getAmount());
        if ("DEBITED".equals(resp.getStatus())) return ResponseEntity.ok(resp);
        return ResponseEntity.badRequest().body(resp);
    }
}
