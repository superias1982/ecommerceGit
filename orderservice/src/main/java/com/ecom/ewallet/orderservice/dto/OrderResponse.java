package com.ecom.ewallet.orderservice.dto;

import lombok.Builder;

@Builder
public record OrderResponse(Long orderId,String status,Long paymentId,
                            Double amount,
                            String paymentMethod,String paymentStatus) {
}
