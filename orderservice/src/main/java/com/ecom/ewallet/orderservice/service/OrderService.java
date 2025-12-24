package com.ecom.ewallet.orderservice.service;

import com.ecom.ewallet.orderservice.dto.OrderRequest;
import com.ecom.ewallet.orderservice.dto.OrderResponse;
import com.ecom.ewallet.orderservice.dto.PaymentRequest;
import com.ecom.ewallet.orderservice.dto.PaymentResponse;
import com.ecom.ewallet.orderservice.model.EcomOrders;
import com.ecom.ewallet.orderservice.repository.OrderRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.elasticsearch.ElasticsearchProperties;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;


@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final WebClient.Builder restClientBuilder;

    public OrderResponse createOrder(OrderRequest orderRequest) {
        // Business logic to create an ecomOrders
        EcomOrders ecomOrders = EcomOrders.builder().id(orderRequest.customerId())
                        .amount(orderRequest.amount())
                                .paymentMethod(orderRequest.paymentMethod())
                                        .status("CREATED").build();


        EcomOrders savedEcomOrders = orderRepository.save(ecomOrders);

        return OrderResponse.builder().orderId(savedEcomOrders.getId())
                .status(savedEcomOrders.getStatus()).build();
    }
    @Transactional
    public OrderResponse syncPaymentStatus(OrderRequest orderRequest) {
        EcomOrders ecomOrders = EcomOrders.builder()
                .customerId(orderRequest.customerId())
                .amount(orderRequest.amount())
                .paymentMethod(orderRequest.paymentMethod())
                .status("CREATED").build();


        EcomOrders savedEcomOrders = orderRepository.save(ecomOrders);
        /*PaymentResponse paymentResponse = restClientBuilder.build()
                .post()
                //.uri("lb://paymentservice/api/payments/create")
                .uri("lb://paymentservice/api/payments/ashyncdelivery/create")
                .body(PaymentRequest.builder()
                        .orderId(savedEcomOrders.getId())
                        .amount(savedEcomOrders.getAmount())
                        .paymentMethod(savedEcomOrders.getPaymentMethod())
                        .build())
                .retrieve()
                .body(PaymentResponse.class);*/
        PaymentResponse paymentResponse = restClientBuilder.build().post()
                .uri("lb://paymentservice/api/payments/ashyncdelivery/create")
                .bodyValue(PaymentRequest.builder()
                        .orderId(savedEcomOrders.getId())
                        .amount(savedEcomOrders.getAmount())
                        .paymentMethod(savedEcomOrders.getPaymentMethod())
                        .build())
                .retrieve()
                .bodyToMono(PaymentResponse.class).block();
        return OrderResponse.builder().orderId(paymentResponse.orderId())
                .paymentId(paymentResponse.paymentId())
                .paymentMethod(paymentResponse.paymentMethod())
                .paymentStatus(paymentResponse.status())
                .amount(paymentResponse.amount())
                .status(ecomOrders.getStatus()).build();


    }
}
