package com.ecom.ewallet.paymentservice.dto;

import lombok.Builder;

@Builder
public record PaymentResponse(Long paymentId, Long orderId, Double amount,
                              String paymentMethod, String status,Long deliveryId,
                              String deliveryStatus,
String address) {
}
