package nic.dto;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import nic.enums.OrderStatus;
import nic.enums.PaymentStatus;

@Getter
@Setter
@RequiredArgsConstructor
public class OrderStatusUpdateRequest {

    private String orderId;
    private OrderStatus status; // "PAID", "CANCELLED"
    private PaymentStatus paymentStatus;
    

}
