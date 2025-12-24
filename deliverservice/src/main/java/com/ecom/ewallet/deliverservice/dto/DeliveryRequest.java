package com.ecom.ewallet.deliverservice.dto;

public record DeliveryRequest(Long orderId,
                              String address) {
}
