package com.ecom.ewallet.paymentservice.service;

import com.ecom.ewallet.paymentservice.dto.DeliveryRequest;
import com.ecom.ewallet.paymentservice.dto.DeliveryResponse;
import com.ecom.ewallet.paymentservice.dto.PaymentRequest;
import com.ecom.ewallet.paymentservice.dto.PaymentResponse;
import com.ecom.ewallet.paymentservice.model.Payment;
import com.ecom.ewallet.paymentservice.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;

    private final WebClient.Builder restclientBuilder;

    public PaymentResponse createPayment(PaymentRequest paymentRequest) {
        Payment payment = Payment.builder()
                .orderId(paymentRequest.orderId())
                .amount(paymentRequest.amount())
                .paymentMethod(paymentRequest.paymentMethod())
                .status("COMPLETED")
                .build();
        Payment pay = paymentRepository.save(payment);
        return PaymentResponse.builder().paymentId(pay.getPaymentId())
                .orderId(pay.getOrderId())
                .amount(pay.getAmount())
                .paymentMethod(pay.getPaymentMethod())
                .status(pay.getStatus())
                .build();

    }

    @Async
    @Transactional
    public CompletableFuture<PaymentResponse> asynchDeliveryFromPayment
            (PaymentRequest paymentRequest) {
        Payment payment = Payment.builder()
                .orderId(paymentRequest.orderId())
                .amount(paymentRequest.amount())
                .paymentMethod(paymentRequest.paymentMethod())
                .status("COMPLETED_Ashyc")
                .build();
        Payment pay= paymentRepository.save(payment);
      /*  DeliveryResponse deliveryResponse = restclientBuilder.build()
                .post()
                .uri("lb://DELIVERSERVICE/api/delivery/create")
                .body(DeliveryRequest.builder().orderId(pay.getOrderId())
                        .address("123 Main St").build())
                .retrieve()
                .body(DeliveryResponse.class);*/
        Mono<DeliveryResponse> deliveryResponseMono = restclientBuilder.build()
                .post()
                .uri("lb://DELIVERSERVICE/api/delivery/create")
                .bodyValue(DeliveryRequest.builder().orderId(pay.getOrderId())
                        .address("123 Main St").build())
                .retrieve()
                .bodyToMono(DeliveryResponse.class);


        return CompletableFuture.completedFuture(PaymentResponse.builder()
                .deliveryId(deliveryResponseMono.block().deliverId())
                .deliveryStatus(deliveryResponseMono.block().status())
                .paymentMethod(pay.getPaymentMethod()).amount(pay.getAmount())
                .paymentId(pay.getPaymentId())
                .status(pay.getStatus())
                .orderId(deliveryResponseMono.block().orderId())
                .address(deliveryResponseMono.block().address())
                .build());


    }
}
