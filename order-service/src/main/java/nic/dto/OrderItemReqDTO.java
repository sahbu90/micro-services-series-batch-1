package nic.dto;

import lombok.Data;

@Data
public class OrderItemReqDTO {

	private String productId;
	private int quantity;
}
