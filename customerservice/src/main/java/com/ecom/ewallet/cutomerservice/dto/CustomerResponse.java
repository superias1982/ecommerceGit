package com.ecom.ewallet.cutomerservice.dto;

import lombok.Builder;

@Builder
public record CustomerResponse(long customerId,
                               String name,
                               long phonenumber,
                               String email,
                               String status) {
}
