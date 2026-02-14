package nic.listener;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nic.enums.OrderStatus;
import nic.enums.PaymentStatus;
import nic.events.PaymentCompletedEvents;
import nic.service.OrderService;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class PaymentEventListener {

    private final OrderService orderService;
    private final ObjectMapper objectMapper;


    @KafkaListener(topics="payment-events", groupId="order-service-group")
    public void consume(String message) {

        try {
            log.info("Received payment event message: {}", message);
            PaymentCompletedEvents event = objectMapper.readValue(message, PaymentCompletedEvents.class);
            log.info("Deserialized PaymentCompletedEvent: {}", event);
//            orderService.updateOrderStatus(event.getOrderId(), OrderStatus.valueOf(event.getPaymentStatus()));
            if (PaymentStatus.SUCCESS.equals(event.getPaymentStatus())) {
                orderService.updateOrderStatus(event.getOrderId(), OrderStatus.PAID);
            } else {
                orderService.updateOrderStatus(event.getOrderId(), OrderStatus.CANCELLED);
            }

            log.info("Order {} status updated to {}", event.getOrderId(), event.getPaymentStatus());
        } catch (JsonProcessingException e) {
            log.error("Error deserializing payment event message: {}", e.getMessage());
            throw new RuntimeException("Error deserializing payment event message", e);
        }
        catch(Exception e) {
        	log.error("Failed to process payment event: {}", message, e);
            throw new RuntimeException(e);

        }
    }
}