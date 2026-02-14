package nic.service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import nic.dto.ProductRequestDTO;
import nic.dto.ProductRespDTO;
import nic.entity.Category;
import nic.entity.Product;
import nic.exception.ResourceNotFoundException;
import nic.repo.CategoryRepo;
import nic.repo.ProductRepo;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{
	
	private final ProductRepo productRepo;
	private final CategoryRepo categoryRepo;

	@Override
	public ProductRespDTO createProduct(ProductRequestDTO requestDTO) {
		Category category = categoryRepo.findById(requestDTO.getCategoryId())
		.orElseThrow(() -> new ResourceNotFoundException("Category not found"));
		Product product = new Product();
		product.setName(requestDTO.getName());
		product.setDescription(requestDTO.getDescription());
		product.setPrice(requestDTO.getPrice());
		product.setStockQuantity(requestDTO.getStockQuantity());
		product.setCategory(category);
		Product saveProduct = productRepo.save(product);
		return convertToDTO(saveProduct);
	}

	@Override
	public List<ProductRespDTO> getAllProducts() {
		return productRepo.findAll().stream().map(this::convertToDTO).toList();
	}

	@Override
	public ProductRespDTO getProductById(String productId) {
		Product product = productRepo.findById(productId)
		.orElseThrow(() -> new ResourceNotFoundException("Product not found"));
		return convertToDTO(product);
	}

	@Override
	public ProductRespDTO updateStock(String productId, Integer stockQuantity) {
		Product product = productRepo.findById(productId)
		.orElseThrow(() -> new ResourceNotFoundException("product not found"));
		//product.setStockQuantity(product.getStockQuantity() +stockQuantity);
		int updatedStock = product.getStockQuantity() + stockQuantity;
		if (updatedStock < 0) {
		    throw new IllegalArgumentException("Stock cannot be negative");
		}
		product.setStockQuantity(updatedStock);

		Product saveProduct = productRepo.save(product);
		return convertToDTO(saveProduct);
	}

	private ProductRespDTO convertToDTO(Product product) {
		ProductRespDTO productRespDTO = new ProductRespDTO();
		productRespDTO.setProductId(product.getProductId());
		productRespDTO.setName(product.getName());
		productRespDTO.setDescription(product.getDescription());
		productRespDTO.setPrice(product.getPrice());
		productRespDTO.setStockQuantity(product.getStockQuantity());
		productRespDTO.setInStock(product.getInStock());
		productRespDTO.setCategoryName(product.getCategory().getName());
		productRespDTO.setCategoryId(product.getCategory().getCategoryId());
		return productRespDTO;
		
	}

	@Override
	public String deleteProduct(String productId) {
		Product product = productRepo.findById(productId)
		.orElseThrow(() -> new ResourceNotFoundException( "Product not found"));
		productRepo.delete(product);
		return "Product "+product.getName()+ " deleted Successfully.";
	}
	
//	private ExtendedCategoryResponseDTO convertToExtendedCategoryResponseDTO(Category category) {
//		category.get
//	}
}
