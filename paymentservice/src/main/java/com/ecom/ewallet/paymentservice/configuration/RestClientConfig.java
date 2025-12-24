package com.ecom.ewallet.paymentservice.configuration;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.Async;
import org.springframework.web.reactive.function.client.WebClient;


@Configuration
public class RestClientConfig {

    @Bean
    @LoadBalanced
    public WebClient.Builder restClientBuilder() {
        return WebClient.builder();
    }
}
