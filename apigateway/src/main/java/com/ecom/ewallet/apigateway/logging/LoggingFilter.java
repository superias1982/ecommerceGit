package com.ecom.ewallet.apigateway.logging;

import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class LoggingFilter extends AbstractGatewayFilterFactory<Object> {

    @Override
    public GatewayFilter apply(Object config) {
        return (exchange, chain) -> {
            System.out.println("Request Path = " + exchange.getRequest().getURI());
            return chain.filter(exchange)
                    .then(Mono.fromRunnable(
                            () -> System.out.println("Response Code = " + exchange.getResponse().getStatusCode())
                    ));
        };
    }
}

