package nic.service;

import java.util.List;

import nic.dto.CategoryReqDTO;
import nic.dto.CategoryRespDTO;
import nic.dto.ExtendedCategoryResponseDTO;

public interface CategorService {

	CategoryRespDTO createCategory(CategoryReqDTO categoryReqDTO);
	ExtendedCategoryResponseDTO getCategoryById(String categoryId);
	List<ExtendedCategoryResponseDTO> getAllCategories();
	CategoryRespDTO updateCategory(String categoryId, CategoryReqDTO categoryReqDTO);
	void deleteCategory(String categoryId);

	
}
