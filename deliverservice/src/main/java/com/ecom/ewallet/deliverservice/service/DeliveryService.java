package com.ecom.ewallet.deliverservice.service;

import com.ecom.ewallet.deliverservice.dto.DeliveryRequest;
import com.ecom.ewallet.deliverservice.dto.DeliveryResponse;
import com.ecom.ewallet.deliverservice.repository.DeliveryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeliveryService {

    private final DeliveryRepository deliveryRepository;

    public DeliveryResponse createDelivery(DeliveryRequest deliveryRequest) {
        var delivery = deliveryRepository.save(
                com.ecom.ewallet.deliverservice.model.Delivery.builder()
                        .orderId(deliveryRequest.orderId())
                        .address(deliveryRequest.address())
                        .status("DELIVERED")
                        .build()
        );

        return new DeliveryResponse(
                delivery.getDeliverId(),
                delivery.getOrderId(),
                delivery.getAddress(),
                delivery.getStatus()
        );
    }

}
