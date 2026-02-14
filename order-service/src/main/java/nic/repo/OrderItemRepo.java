package nic.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import nic.entity.OrderItem;

public interface OrderItemRepo extends JpaRepository<OrderItem, String>{

	public List<OrderItem> findByOrderId(String orderId);
}
	