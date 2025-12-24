package com.ecom.ewallet.orderservice.dto;

public record OrderRequest(Long customerId,Double amount,String paymentMethod) {
}
