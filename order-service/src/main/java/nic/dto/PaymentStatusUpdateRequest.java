package nic.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import nic.enums.PaymentStatus;

@Data
@AllArgsConstructor
public class PaymentStatusUpdateRequest {
    private String orderId;
    private PaymentStatus paymentStatus;
}
