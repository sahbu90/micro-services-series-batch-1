package nic.mapper;

import nic.dto.ProductRequestDTO;
import nic.dto.ProductRespDTO;
import nic.entity.Product;

public class ProductMapping {

//    public static ProductRequestDTO toProductRespDTO(Product product) {
//
//        ProductRequestDTO dto = new ProductRequestDTO();
//
//        dto.setProductId(product.getProductId());
//        dto.setName(product.getName());
//        dto.setDescription(product.getDescription());
//
//        // ✅ PRICE FIX
//        dto.setPrice(product.getPrice());
//
//        dto.setStockQuantity(product.getStockQuantity());
//        dto.setInStock(product.getInStock());
//
//        // ✅ CATEGORY FIX (safe)
//        if (product.getCategory() != null) {
//            dto.setCategoryId(product.getCategory().getCategoryId());
//            dto.setCategoryName(product.getCategory().getName());
//        }
//
//        return dto;
//    }
	  public static ProductRespDTO toProductRespDTO(Product product) {

		  ProductRespDTO dto = new ProductRespDTO();

	        dto.setProductId(product.getProductId());
	        dto.setName(product.getName());
	        dto.setDescription(product.getDescription());

	        // ✅ PRICE FIX
	        dto.setPrice(product.getPrice());

	        dto.setStockQuantity(product.getStockQuantity());
	        dto.setInStock(product.getInStock());

	        // ✅ CATEGORY FIX (safe)
	        if (product.getCategory() != null) {
	            dto.setCategoryId(product.getCategory().getCategoryId());
	            dto.setCategoryName(product.getCategory().getName());
	        }

	        return dto;
	    }
    public static Product toProductEntity(ProductRequestDTO dto) {

        Product product = new Product();

        product.setProductId(dto.getProductId());
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setStockQuantity(dto.getStockQuantity());
        product.setInStock(dto.getInStock());

        return product;
    }
}
