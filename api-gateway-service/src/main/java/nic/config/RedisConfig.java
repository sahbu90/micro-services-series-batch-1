package nic.config;

import java.util.Optional;

import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import reactor.core.publisher.Mono;

@Configuration
public class RedisConfig {

    @Bean
    public KeyResolver ipKeyResolver() {
        return exchange -> {

            String ip = Optional.ofNullable(
                    exchange.getRequest().getHeaders().getFirst("X-Forwarded-For"))
                    .map(x -> x.split(",")[0])
                    .orElseGet(() -> Optional.ofNullable(exchange.getRequest().getRemoteAddress())
                            .map(addr -> addr.getAddress().getHostAddress())
                            .orElse("UNKNOWN"));

            return Mono.just(ip);
        };
    }
}
