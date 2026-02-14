package nic.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import nic.entity.Payment;

public interface PaymentRepo extends JpaRepository<Payment, String> {

	Payment getPaymentByOrderId(String orderId);

}
