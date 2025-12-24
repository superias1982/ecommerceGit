package com.ecom.ewallet.orderservice.controller;

import com.ecom.ewallet.orderservice.dto.OrderRequest;
import com.ecom.ewallet.orderservice.dto.OrderResponse;
import com.ecom.ewallet.orderservice.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;


    @PostMapping("/orders/create")
    public ResponseEntity<OrderResponse> createOrder(@RequestBody
                                                     OrderRequest orderRequest){
        OrderResponse orderResponse=orderService.createOrder(orderRequest);
        return ResponseEntity.ok(orderResponse);
    }

    @PostMapping("/orders/syncpayment")
    public ResponseEntity<OrderResponse> syncPaymentStatus(@RequestBody
                                                    OrderRequest orderRequest){

        return ResponseEntity.ok(orderService.syncPaymentStatus(orderRequest));
    }
}
