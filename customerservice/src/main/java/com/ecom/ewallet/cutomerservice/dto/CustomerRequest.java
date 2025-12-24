package com.ecom.ewallet.cutomerservice.dto;

import lombok.Builder;


public record CustomerRequest(String name,long phonenumber,String email) {
}
