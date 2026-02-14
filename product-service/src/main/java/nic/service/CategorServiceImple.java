package nic.service;

import java.util.List;

import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;
import nic.dto.CategoryReqDTO;
import nic.dto.CategoryRespDTO;
import nic.dto.ExtendedCategoryResponseDTO;
import nic.entity.Category;
import nic.exception.ResourceNotFoundException;
import nic.mapper.CategoryMapping;
import nic.mapper.ProductMapping;
import nic.repo.CategoryRepo;

@Service
public class CategorServiceImple implements CategorService{

	private final CategoryRepo categoryRepo;
	
	public CategorServiceImple(CategoryRepo categoryRepo) {
		this.categoryRepo = categoryRepo;
	}

	@Override
	public CategoryRespDTO createCategory(CategoryReqDTO categoryReqDTO) {
		Category category = new Category();
		category.setName(categoryReqDTO.getName());
		category.setDescription(categoryReqDTO.getDescription());
		Category savedCategory = categoryRepo.save(category);
		return CategoryMapping.toCategoryRespDTO(savedCategory);
	}

	@Override
	@Transactional(readOnly = true)
	public ExtendedCategoryResponseDTO getCategoryById(String categoryId) {
		Category category = categoryRepo.findById(categoryId)
		.orElseThrow(() -> new RuntimeException("Category mpt found"));
		return CategoryMapping.toExtendedCategoryRespDTO(category);
	}

	@Override
	public List<ExtendedCategoryResponseDTO> getAllCategories() {
	    System.out.println("Fetching all categories");
	    return categoryRepo.findAllWithProducts()
	            .stream()
	            .map(this::convertToExtendedCategoryRespDTO)
	            .toList();
	}


	@Override
	public CategoryRespDTO updateCategory(String categoryId, CategoryReqDTO categoryReqDTO) {
		 Category category = categoryRepo.findById(categoryId).orElseThrow(() -> new ResourceNotFoundException("Category not found"));
		 category.setName(categoryReqDTO.getName());
		 category.setDescription(categoryReqDTO.getDescription());
		 Category updateCategory = categoryRepo.save(category);
		 return CategoryMapping.toCategoryRespDTO(updateCategory);
	}

	@Override
	public void deleteCategory(String categoryId) {
		Category category = categoryRepo.findById(categoryId).orElseThrow(() -> new ResourceNotFoundException("Category not found"));
		categoryRepo.delete(category);
	}

	private ExtendedCategoryResponseDTO convertToExtendedCategoryRespDTO(Category category) {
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
