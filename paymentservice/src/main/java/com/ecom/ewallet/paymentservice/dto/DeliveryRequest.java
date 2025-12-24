package com.ecom.ewallet.paymentservice.dto;

import lombok.Builder;

@Builder
public record DeliveryRequest(Long orderId,
                              String address) {
}
