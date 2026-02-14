package nic.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping;

import reactor.core.publisher.Mono;
@RestController
@RequestMapping("/fallback")
public class FallbackController {

    @RequestMapping("/category")
    public Mono<ResponseEntity<String>> categoryFallback() {
        return Mono.just(
            ResponseEntity
                .status(HttpStatus.SERVICE_UNAVAILABLE)
                .body("Category service is temporarily unavailable. Please try again.")
        );
    }

    @RequestMapping("/product")
    public Mono<ResponseEntity<String>> productFallback() {
        return Mono.just(
            ResponseEntity
                .status(HttpStatus.SERVICE_UNAVAILABLE)
                .body("Product service is temporarily unavailable. Please try again.")
        );
    }
}
