package nic.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nic.dto.ProductRequestDTO;
import nic.dto.ProductRespDTO;
import nic.service.ProductService;
import java.util.List;


@RestController
@RequestMapping("/products")
public class ProductController {

	private final ProductService productService;

	public ProductController(ProductService productService) {
		this.productService = productService;
	}
	
	@GetMapping("/{productId}")
	public ProductRespDTO getProductById(@PathVariable String productId) {
		return productService.getProductById(productId);
	}
	
	@PostMapping
	public ProductRespDTO createProduct(@RequestBody ProductRequestDTO productRequestDTO) {
		return productService.createProduct(productRequestDTO);
	}
	@GetMapping
	public List<ProductRespDTO> getAllProducst(){
		return productService.getAllProducts();
	}
	
//	@GetMapping("/{productId}/stock")
//	public ProductRespDTO updateStock(@PathVariable String productId, @RequestParam Integer stockQuantity) {
//		return productService.updateStock(productId, stockQuantity);
//	}
	
	@PatchMapping("/{productId}/stock")
	public ProductRespDTO updateStock(
	        @PathVariable String productId,
	        @RequestParam Integer stockQuantity) {

	    return productService.updateStock(productId, stockQuantity);
	}

	
	@DeleteMapping("/{productId}")
	public String deleteProduct(@PathVariable String productId) {
		return productService.deleteProduct(productId);
	}
}
