package com.ecom.ewallet.cutomerservice.repository;

import com.ecom.ewallet.cutomerservice.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Long> {
}
