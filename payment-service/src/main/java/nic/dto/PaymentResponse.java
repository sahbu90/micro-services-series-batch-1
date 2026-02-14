package nic.dto;

import java.time.LocalDateTime;

import lombok.Data;
import nic.enums.PaymentStatus;

@Data
public class PaymentResponse {
private String paymentId;
private String orderId;
private String customerId;
private double amount;
private LocalDateTime paymentDate;
private PaymentStatus paymentStatus;
private String transactionId;
	
}
