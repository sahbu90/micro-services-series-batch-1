package nic.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import nic.enums.OrderStatus;
import nic.enums.PaymentStatus;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderStatusUpdateRequest {

	private String orderId;	
	private OrderStatus status;
}
