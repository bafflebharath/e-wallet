package org.ecom.payment.controller;

import org.ecom.payment.dto.PaymentRequest;
import org.ecom.payment.dto.PaymentResponse;
import org.ecom.payment.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/pay")
    public ResponseEntity<PaymentResponse> pay(@RequestBody PaymentRequest request) {
        PaymentResponse response = paymentService.processPayment(request);
        if ("SUCCESS".equals(response.getStatus())) return ResponseEntity.ok(response);
        return ResponseEntity.badRequest().body(response);
    }
}
