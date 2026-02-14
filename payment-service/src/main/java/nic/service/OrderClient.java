package nic.service;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import nic.dto.OrderStatusUpdateRequest;
import nic.dto.PaymentStatusUpdateRequest;
import nic.enums.OrderStatus;
import nic.enums.PaymentStatus;

@Component
public class OrderClient {

    private final WebClient webClient;

    public OrderClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public void updateOrderStatus(String orderId, OrderStatus status) {

    	OrderStatusUpdateRequest request =
    	        new OrderStatusUpdateRequest(orderId, status);

    	webClient.patch()
//        .uri("http://order-service/orders/{orderId}/status", orderId)
        .uri("http://api-gateway-service:5001/api/v1/orders/{orderId}/status", orderId)
        .bodyValue(request)
        .retrieve()
        .onStatus(
            statusCode -> statusCode.is4xxClientError() || statusCode.is5xxServerError(),
            response -> response.bodyToMono(String.class)
                .map(body -> new RuntimeException("Order update failed: " + body))
        )
        .bodyToMono(Void.class)
        .block();
    }
}
