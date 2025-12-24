package com.ecom.ewallet.cutomerservice.controller;

import com.ecom.ewallet.cutomerservice.dto.CustomerRequest;
import com.ecom.ewallet.cutomerservice.dto.CustomerResponse;
import com.ecom.ewallet.cutomerservice.model.Customer;
import com.ecom.ewallet.cutomerservice.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping("/customer/create")
    public ResponseEntity<CustomerResponse> createCustomer(
            @RequestBody CustomerRequest customerRequest
    ) {
        Customer customer=Customer.builder().name(customerRequest.name())
                        .phonenumber(customerRequest.phonenumber())
                                .email(customerRequest.email()).build();
        return ResponseEntity.ok(customerService.createCustomer(customer));
    }

}
