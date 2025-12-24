package com.ecom.ewallet.orderservice.repository;

import com.ecom.ewallet.orderservice.model.EcomOrders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<EcomOrders, Long> {
}
