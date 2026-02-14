package nic.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import nic.enums.PaymentStatus;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Payment {

	@Id
	private String paymentId;
	private String orderId;
	private double amount;
	private String customerId;
	private LocalDateTime paymentDate;
	private PaymentStatus paymentStatus;
	private String transactionId;
	
}
