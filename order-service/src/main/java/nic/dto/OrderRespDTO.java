package nic.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import nic.entity.OrderItem;
import nic.enums.OrderStatus;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderRespDTO {

	private String orderId;
	private String customerId;
	private LocalDateTime oderDate;
	private Double totalAmount;
	private OrderStatus orderStatus;
	private List<OrderItem> items;
}
