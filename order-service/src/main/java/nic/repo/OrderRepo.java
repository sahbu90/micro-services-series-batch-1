package nic.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import nic.entity.Order;

public interface OrderRepo extends JpaRepository<Order, String>{

	List<Order> findByCustomerId(String customerId);

}
