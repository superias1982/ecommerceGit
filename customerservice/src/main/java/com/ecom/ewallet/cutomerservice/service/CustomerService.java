package com.ecom.ewallet.cutomerservice.service;


import com.ecom.ewallet.cutomerservice.dto.CustomerResponse;
import com.ecom.ewallet.cutomerservice.model.Customer;
import com.ecom.ewallet.cutomerservice.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerResponse createCustomer(Customer customer){
        customer = customerRepository.save(customer);
        return CustomerResponse.builder().customerId(customer.getCustomerId())
                .name(customer.getName())
                .phonenumber(customer.getPhonenumber())
                .email(customer.getEmail())
                .status("Success")
                .build();
    }

}
