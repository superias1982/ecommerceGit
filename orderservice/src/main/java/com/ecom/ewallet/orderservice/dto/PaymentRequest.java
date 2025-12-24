package com.ecom.ewallet.orderservice.dto;

import lombok.Builder;

@Builder
public record PaymentRequest(Long orderId, Double amount, String paymentMethod) {
}
