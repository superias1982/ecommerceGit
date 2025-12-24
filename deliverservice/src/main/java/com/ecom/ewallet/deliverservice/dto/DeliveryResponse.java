package com.ecom.ewallet.deliverservice.dto;

public record DeliveryResponse(Long deliverId, Long orderId,
                               String address, String status) {
}
