package nic.config;

import java.util.Optional;
import java.util.UUID;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

@Component
public class CorrelationIdFilter implements GlobalFilter {

    private static final String CORRELATION_ID = "X-Correlation-Id";

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        String correlationId =
            Optional.ofNullable(
                exchange.getRequest().getHeaders().getFirst(CORRELATION_ID)
            ).orElse(UUID.randomUUID().toString());

        ServerHttpRequest request = exchange.getRequest()
            .mutate()
            .header(CORRELATION_ID, correlationId)
            .build();

        return chain.filter(exchange.mutate().request(request).build());
    }

	
}
