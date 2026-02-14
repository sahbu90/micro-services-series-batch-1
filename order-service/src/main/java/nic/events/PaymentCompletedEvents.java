package nic.events;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import nic.enums.OrderStatus;
import nic.enums.PaymentStatus;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentCompletedEvents {

	private String orderId;
	private PaymentStatus paymentStatus;

}
