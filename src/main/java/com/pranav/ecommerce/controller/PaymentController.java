package com.pranav.ecommerce.controller;

import com.pranav.ecommerce.dto.PaymentRequest;
import com.pranav.ecommerce.dto.PaymentResponse;
import com.pranav.ecommerce.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/create")
    public ResponseEntity<PaymentResponse> createPayment(@Valid @RequestBody PaymentRequest request) {
        PaymentResponse paymentResponse = paymentService.createPayment(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentResponse);
    }
}