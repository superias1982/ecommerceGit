package com.ecom.ewallet.deliverservice.controller;


import com.ecom.ewallet.deliverservice.dto.DeliveryRequest;
import com.ecom.ewallet.deliverservice.dto.DeliveryResponse;
import com.ecom.ewallet.deliverservice.repository.DeliveryRepository;
import com.ecom.ewallet.deliverservice.service.DeliveryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class DeliveryController {

    private final DeliveryService deliveryService;

    @PostMapping("/delivery/create")
    public ResponseEntity<DeliveryResponse> createDelivery(@RequestBody
                                                           DeliveryRequest deliveryRequest) {

        return ResponseEntity.ok(deliveryService.createDelivery(deliveryRequest));
    }
}
