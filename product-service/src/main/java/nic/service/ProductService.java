package nic.service;

import java.util.List;

import nic.dto.ProductRequestDTO;
import nic.dto.ProductRespDTO;

public interface ProductService {

	ProductRespDTO createProduct(ProductRequestDTO requestDTO);

	//void deleteProduct(String productId);

	List<ProductRespDTO> getAllProducts();

	//List<ProductRespDTO> getAllProductsByCategory();

	ProductRespDTO getProductById(String productId);
	
	ProductRespDTO updateStock(String productId, Integer stockQuantity);

	String deleteProduct(String productId);

}
