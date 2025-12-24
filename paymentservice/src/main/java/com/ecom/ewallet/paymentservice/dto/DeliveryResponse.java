package com.ecom.ewallet.paymentservice.dto;

import lombok.Builder;

@Builder
public record DeliveryResponse(Long deliverId, Long orderId,
                               String address, String status) {
}
