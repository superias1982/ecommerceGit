package com.ecom.ewallet.paymentservice.controller;

import com.ecom.ewallet.paymentservice.dto.PaymentRequest;
import com.ecom.ewallet.paymentservice.dto.PaymentResponse;
import com.ecom.ewallet.paymentservice.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/payments/create")
    public ResponseEntity<PaymentResponse> createPayment(@RequestBody PaymentRequest
                                                                 paymentRequest ) {
        PaymentResponse paymentResponse = paymentService.createPayment(paymentRequest);
        return ResponseEntity.ok(paymentResponse);
    }

    @PostMapping("/payments/ashyncdelivery/create")
    public ResponseEntity<PaymentResponse> asynchDeliveryFromPayment(@RequestBody PaymentRequest
                                                                 paymentRequest ) throws Exception {
        PaymentResponse paymentResponse = paymentService.asynchDeliveryFromPayment(paymentRequest).get();
        return ResponseEntity.ok(paymentResponse);
    }
}
