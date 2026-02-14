package nic.dto;

import java.util.List;

import lombok.Data;

@Data
public class OrderReqDTO {
	
	private String customerId;
	private List<OrderItemReqDTO> items;

}
