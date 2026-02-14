package nic.service;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nic.dto.PaymentRequest;
import nic.dto.PaymentResponse;
import nic.entity.Payment;
import nic.enums.PaymentStatus;
import nic.events.PaymentCompletedEvents;
import nic.repo.PaymentRepo;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {

    private final PaymentRepo paymentRepository;
    //private final KafkaTemplate<String, String> kafkaTemplate;
    private final KafkaTemplate<String, PaymentCompletedEvents> kafkaTemplate;

  //  private final ObjectMapper objectMapper;
//    private OrderClient orderClient;



    public PaymentResponse processPayment(PaymentRequest paymentRequestDTO) {
        String paymentId = generatePaymentId();
        Payment payment = new Payment();
        payment.setPaymentId(paymentId);
        payment.setOrderId(paymentRequestDTO.getOrderId());
        payment.setCustomerId(paymentRequestDTO.getCustomerId());
        payment.setAmount(paymentRequestDTO.getAmount());
        payment.setPaymentDate(LocalDateTime.now());
        boolean paymentSuccess = new Random().nextBoolean();
        if( paymentSuccess ) {
            payment.setPaymentStatus(PaymentStatus.SUCCESS);
            payment.setTransactionId(UUID.randomUUID().toString());
           // orderClient.updateOrderStatus(paymentRequestDTO.getOrderId(), "CONFIRMED");
        } else {
            payment.setPaymentStatus(PaymentStatus.FAILED);
            payment.setTransactionId("N/A");
          //  orderClient.updateOrderStatus(paymentRequestDTO.getOrderId(), "CANCELLED");
        }
        paymentRepository.save(payment);
        PaymentStatus status =
                paymentSuccess ? PaymentStatus.SUCCESS : PaymentStatus.CANCELLED;

        log.info("Payment {} successfully processed", paymentId);
        updatePaymentStatus(paymentRequestDTO.getOrderId(), status);
        PaymentResponse paymentResponseDTO = new PaymentResponse();
        paymentResponseDTO.setPaymentId(paymentId);
        paymentResponseDTO.setOrderId(payment.getOrderId());
        paymentResponseDTO.setCustomerId(payment.getCustomerId());
        paymentResponseDTO.setAmount(payment.getAmount());
        paymentResponseDTO.setPaymentStatus(payment.getPaymentStatus());
        paymentResponseDTO.setPaymentDate(LocalDateTime.now());
        paymentResponseDTO.setTransactionId(payment.getTransactionId());
        return paymentResponseDTO;

    }

    public PaymentResponse getPaymentByOrderId(String orderId) {
        Payment payment = paymentRepository.findById(orderId).orElse(null);
        if (payment == null) {
            return null; // or throw an exception
        }
        PaymentResponse paymentResponseDTO = new PaymentResponse();
        paymentResponseDTO.setPaymentId(payment.getPaymentId());
        paymentResponseDTO.setOrderId(payment.getOrderId());
        paymentResponseDTO.setAmount(payment.getAmount());
        paymentResponseDTO.setPaymentStatus(payment.getPaymentStatus());
        paymentResponseDTO.setTransactionId(payment.getTransactionId());
        return paymentResponseDTO;
    }

//    public void updatePaymentStatus(String orderId, String status) {
//        try {
//            log.info("Updating payment status for payment {}", orderId);
//            PaymentCompletedEvents event = new PaymentCompletedEvents(orderId, status);
//            String eventString = objectMapper.writeValueAsString(event);
//            kafkaTemplate.send("payment-events", eventString);
//            log.info("Payment status update event sent to Kafka for payment {}", orderId);
//        } catch (Exception e) {
//            log.error("Failed to update payment status for order {}: {}", orderId, e.getMessage());
//            throw new RuntimeException("Failed to update payment status", e);
//        }
//
//
//    }
    public void updatePaymentStatus(String orderId, PaymentStatus status) {
        try {
//            PaymentCompletedEvents event =
//                    new PaymentCompletedEvents(orderId, status);
        	PaymentCompletedEvents event =
        		    new PaymentCompletedEvents(orderId, PaymentStatus.SUCCESS);

            kafkaTemplate.send("payment-events", event);

            log.info("Payment event sent for order {}", orderId);
        } catch (Exception e) {
            log.error("Kafka publish failed", e);
            throw new RuntimeException("Failed to update payment status", e);
        }
    }

    private String generatePaymentId() {
        return "pay-" + UUID.randomUUID().toString().substring(0, 8);
    }


}