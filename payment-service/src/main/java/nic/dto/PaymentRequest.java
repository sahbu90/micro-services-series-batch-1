package nic.dto;

import lombok.Data;
import nic.enums.PaymentStatus;

@Data
public class PaymentRequest {

	private String paymentId;
	private String orderId;
	private String customerId;
	private double amount;
	private PaymentStatus paymentStatus;
	private String transactionId;

}
