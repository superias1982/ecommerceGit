package com.ecom.ewallet.paymentservice.dto;

public record PaymentRequest(Long orderId, Double amount, String paymentMethod) {
}
