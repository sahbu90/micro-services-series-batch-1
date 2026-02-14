package nic.dto;

import lombok.Data;

@Data
public class ProductRespDTO {

	private String productId;
	private String name;
	private String description;
	private Double price;
	private Integer stockQuantity;
	private Boolean inStock;
	private String categoryName;
	private String categoryId;
		
}
