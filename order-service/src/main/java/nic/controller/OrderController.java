package nic.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import nic.dto.OrderReqDTO;
import nic.dto.OrderRespDTO;
import nic.dto.OrderStatusUpdateRequest;
import nic.dto.PaymentStatusUpdateRequest;
import nic.enums.OrderStatus;
import nic.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

	private final OrderService orderService;

	public OrderController(OrderService orderService) {
		this.orderService = orderService;
	}
	
	@PostMapping
	public ResponseEntity<?> createOrder(@RequestBody OrderReqDTO orderRequest) {
			OrderRespDTO response = orderService.placeOdre(orderRequest);
			return  ResponseEntity.ok(response);
		}
	
	
	@GetMapping("/{orderId}")
	public ResponseEntity<?> getOrderById(@PathVariable String orderId) {
			OrderRespDTO response = orderService.getOrderById(orderId);
			return  ResponseEntity.ok(response);
	}
	
	@GetMapping("/customer/{customerId}")
	public ResponseEntity<?> getOrdersByCustomerId(@PathVariable String customerId) {	
			return new ResponseEntity<>(orderService.getOrdersByCustomerId(customerId), HttpStatus.OK);
	}
	
	@GetMapping
	public ResponseEntity<?> getAllOrders() {
			return new ResponseEntity<>(orderService.getAllOrders(), HttpStatus.OK);
	}
	
//	@PatchMapping("/{orderId}/status")
//	public ResponseEntity<?> updateOrderStatus(@PathVariable String orderId, @RequestBody OrderStatus status	) {
//			orderService.updateOrderStatus(orderId, status);
//			return  ResponseEntity.ok("Order status updated successfully");
//	}
	@PatchMapping("/{orderId}/status")
	public ResponseEntity<String> updateOrderStatus(
	        @PathVariable String orderId,
	        @RequestBody OrderStatusUpdateRequest request) {

		System.out.println("Received payment status: " + request.getStatus());
	    orderService.updateOrderStatus(orderId, request.getStatus());
	    return ResponseEntity.ok("Order status updated successfully");
	}

}
