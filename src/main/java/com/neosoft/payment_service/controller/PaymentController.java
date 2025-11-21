package com.neosoft.payment_service.controller;


import com.neosoft.payment_service.model.PaymentRequest;
import com.neosoft.payment_service.model.PaymentResponse;
import com.neosoft.payment_service.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/add")
    public ResponseEntity<PaymentResponse> doPayment(@RequestBody PaymentRequest request) {
        PaymentResponse response = paymentService.doPayment(request);
        return ResponseEntity.ok(response);
    }
}