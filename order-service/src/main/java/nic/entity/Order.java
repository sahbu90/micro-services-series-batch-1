package nic.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import nic.enums.OrderStatus;
import nic.enums.PaymentStatus;

@Setter
@Getter
@Entity
@Table(name = "orders")
public class Order {
	
	@Id
	private String orderId;
	private String customerId;
	private LocalDateTime orderDate;
	private double price;
	//private String productId;
	//private int quantity;
	@Enumerated(EnumType.STRING)
	private OrderStatus orderStatus;
	
	@Enumerated(EnumType.STRING)
	private PaymentStatus paymentStatus;

	public Order(String orderId, String customerId, LocalDateTime orderDate, double price, OrderStatus orderStatus,
			PaymentStatus paymentStatus) {
		this.orderId = orderId;
		this.customerId = customerId;
		this.orderDate = orderDate;
		this.price = price;
		this.orderStatus = orderStatus;
		this.paymentStatus = paymentStatus;
	}

	public Order(String orderId, String customerId, LocalDateTime orderDate, double price, OrderStatus orderStatus) {
		this.orderId = orderId;
		this.customerId = customerId;
		this.orderDate = orderDate;
		this.price = price;
		this.orderStatus = orderStatus;
	}

	public Order(String orderId, String customerId, LocalDateTime orderDate, double price,
			PaymentStatus paymentStatus) {
		this.orderId = orderId;
		this.customerId = customerId;
		this.orderDate = orderDate;
		this.price = price;
		this.paymentStatus = paymentStatus;
	}

	public Order() {

	}
	
	
	

}
