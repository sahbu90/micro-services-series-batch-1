package nic.mapper;

import java.util.List;

import org.springframework.web.bind.annotation.RequestBody;

import nic.dto.CategoryRespDTO;
import nic.dto.ExtendedCategoryResponseDTO;
import nic.entity.Category;

public class CategoryMapping {

	public static CategoryRespDTO toCategoryRespDTO( Category category) {
		
		CategoryRespDTO categoryRespDTO = new CategoryRespDTO();
		categoryRespDTO.setCategoryId(category.getCategoryId());
		categoryRespDTO.setName(category.getName());
		categoryRespDTO.setDescription(category.getDescription());
		
		return categoryRespDTO;
	}
	
	
		public static Category toCategoryEntity(CategoryRespDTO categoryRespDTO) {
			
			Category category = new Category();
			category.setCategoryId(categoryRespDTO.getCategoryId());
			category.setName(categoryRespDTO.getName());
			category.setDescription(categoryRespDTO.getDescription());
			
			return category;
		}
		
		// Entity -> DTO (list)
	    public static List<CategoryRespDTO> toListCategoryRespDTO(List<Category> categories) {
	        return categories.stream()
	                .map(CategoryMapping::toCategoryRespDTO)
	                .toList();
	    }
	    
	    public static ExtendedCategoryResponseDTO toExtendedCategoryRespDTO(Category category) {

	        return new ExtendedCategoryResponseDTO(
	                category.getCategoryId(),
	                category.getName(),
	                category.getDescription(),
	                category.getProducts()
	                        .stream()
	                        .map(ProductMapping::toProductRespDTO)
	                        .toList()
	        );
	    }

}
