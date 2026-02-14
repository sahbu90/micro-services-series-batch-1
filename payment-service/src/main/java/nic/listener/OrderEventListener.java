package nic.listener;

import lombok.extern.slf4j.Slf4j;
import nic.dto.PaymentRequest;
import nic.events.OrderCreatedEvent;
import nic.service.PaymentService;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

@Component
@Slf4j
public class OrderEventListener {

    private final PaymentService paymentService;
    private final ObjectMapper objectMapper;

    public OrderEventListener(PaymentService paymentService, ObjectMapper objectMapper) {
        this.paymentService = paymentService;
        this.objectMapper = objectMapper;
    }

    @KafkaListener(topics="order-events", groupId="payment-service-group")
    public void consume(String message) {
        try {
            log.info("Received message: {}", message);
            OrderCreatedEvent orderCreatedEvent = objectMapper.readValue(message, OrderCreatedEvent.class);
            log.info("Deserialized OrderCreatedEvent: {}", orderCreatedEvent);

            PaymentRequest paymentRequestDTO = new PaymentRequest();
            paymentRequestDTO.setOrderId(orderCreatedEvent.getOrderId());
            paymentRequestDTO.setCustomerId(orderCreatedEvent.getCustomerId());
            paymentRequestDTO.setAmount(Double.parseDouble(orderCreatedEvent.getTotalAmount()));

            paymentService.processPayment(paymentRequestDTO);
            log.info("Payment processed for Order ID: {}", orderCreatedEvent.getOrderId());
        } catch(Exception e) {
            log.error("Error processing OrderCreatedEvent: {}", e.getMessage());
            throw new RuntimeException("Error processing OrderCreatedEvent", e);
        }
    }
}