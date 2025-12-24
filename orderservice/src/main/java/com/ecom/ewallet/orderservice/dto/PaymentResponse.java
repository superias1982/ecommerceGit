package com.ecom.ewallet.orderservice.dto;

public record PaymentResponse(Long paymentId, Long orderId, Double amount,
                              String paymentMethod, String status) {
}
