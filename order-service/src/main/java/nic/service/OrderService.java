package nic.service;

import java.util.UUID;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import nic.dto.OrderItemReqDTO;
import nic.dto.OrderReqDTO;
import nic.dto.OrderRespDTO;
import nic.dto.ProductRespDTO;
import nic.entity.Order;
import nic.entity.OrderItem;
import nic.enums.OrderStatus;
import nic.events.OrderCreatedEvent;
import nic.repo.OrderItemRepo;
import nic.repo.OrderRepo;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderService {

	private final OrderRepo orderRepo;
	private final OrderItemRepo orderItemRepo;
	private final ProductClient productClient;
	private final KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate;

	
	public OrderRespDTO placeOdre(OrderReqDTO orderReqDTO) {

	    if (orderReqDTO.getItems() == null || orderReqDTO.getItems().isEmpty()) {
	        throw new IllegalArgumentException("Order items cannot be null or empty");
	    }

	    double totalAmount = 0.0;
	    String orderId = generateOrderId();

	    List<OrderItem> orderItems = new ArrayList<>();

	    for (OrderItemReqDTO item : orderReqDTO.getItems()) {
	        ProductRespDTO productRespDTO =
	                productClient.getProductName(item.getProductId());

	        if (productRespDTO.getStockQuantity() < item.getQuantity()) {
	            throw new RuntimeException(
	                "Product " + item.getProductId() + " is out of stock"
	            );
	        }

	        productClient.updateStock(item.getProductId(), -item.getQuantity());

	        double itemTotal = item.getQuantity() * productRespDTO.getPrice();
	        totalAmount += itemTotal;

	        OrderItem orderItem = new OrderItem(
	                generateOrderItem(),
	                orderId,
	                item.getProductId(),
	                item.getQuantity(),
	                productRespDTO.getPrice()
	        );

	        orderItems.add(orderItem);
	    }

	    Order order = orderRepo.save(
	        new Order(orderId,
	                  orderReqDTO.getCustomerId(),
	                  LocalDateTime.now(),
	                  totalAmount,
	                  OrderStatus.PENDING)
	    );

	    List<OrderItem> savedItems = orderItemRepo.saveAll(orderItems);
	    placedOrderEvent(order);

	    return new OrderRespDTO(
	        order.getOrderId(),
	        order.getCustomerId(),
	        order.getOrderDate(),
	        order.getPrice(),
	        order.getOrderStatus(),
	        savedItems
	    );
	}
	public OrderRespDTO getOrderById(String orderId) {
		Order order = orderRepo.findById(orderId).orElseThrow(()-> new RuntimeException("Order not found"));
		List<OrderItem> items = orderItemRepo.findByOrderId(orderId);
		return new OrderRespDTO(order.getOrderId(), order.getCustomerId(), order.getOrderDate(), order.getPrice(), order.getOrderStatus(), items);
	}
	
	public List<OrderRespDTO> getOrdersByCustomerId(String customerId) {
		List<Order> orders = orderRepo.findByCustomerId(customerId);
		List<OrderRespDTO> orderRespDTOs = new ArrayList<>();
		for(Order order : orders) {
			List<OrderItem> items = orderItemRepo.findByOrderId(order.getOrderId());
			OrderRespDTO orderRespDTO = new OrderRespDTO(order.getOrderId(), order.getCustomerId(), order.getOrderDate(), order.getPrice(), order.getOrderStatus(), items);
			orderRespDTOs.add(orderRespDTO);
		}
		return orderRespDTOs;
	}
	
	public void updateOrderStatus(String orderId, OrderStatus status) {
		Order order = orderRepo.findById(orderId).orElseThrow(()-> new RuntimeException("Order not found: "+orderId));
		order.setOrderStatus(status);
		//order.setPaymentStatus(status);
		orderRepo.save(order);
	}
	
	private String generateOrderId() {
		return "ord-"+UUID.randomUUID().toString().substring(0,8);
	}
	
	private String generateOrderItem() {
		return "item-"+UUID.randomUUID().toString().substring(0,8);
	}

	public List<OrderRespDTO>  getAllOrders() {
		
		return orderRepo.findAll().stream().map(order -> {
			List<OrderItem> items = orderItemRepo.findByOrderId(order.getOrderId());
			return new OrderRespDTO(order.getOrderId(), order.getCustomerId(), order.getOrderDate(), order.getPrice(), order.getOrderStatus(), items);
		}).toList();
	}
	
	public void placedOrderEvent(Order order) {
		
		try {
			OrderCreatedEvent orderCreatedEvent = new OrderCreatedEvent(order.getOrderId(), order.getCustomerId(), String.valueOf(order.getPrice()));
			log.info("Publishing order created event to Kafka for orderId: {}", order.getOrderId());
			kafkaTemplate.send("order-events", 
					orderCreatedEvent);
		} catch (Exception e) {
			log.error("Failed to publish order created event for orderId: {}", order.getOrderId(), e);
			throw new RuntimeException("Failed to publish order created event", e);
		}
	}
	
}
