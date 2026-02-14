package nic.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import nic.dto.CategoryReqDTO;
import nic.dto.CategoryRespDTO;
import nic.dto.ExtendedCategoryResponseDTO;
import nic.service.CategorService;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/categories")
public class CategoryController {

	private CategorService categorService;

	public CategoryController(CategorService categorService) {
		this.categorService = categorService;
	}
	
	@PostMapping
	public CategoryRespDTO createCategory(@RequestBody CategoryReqDTO categoryReqDTO) {
		return categorService.createCategory(categoryReqDTO);
	}
	
	@GetMapping()
	public List<ExtendedCategoryResponseDTO> getAllCategories() {
		return categorService.getAllCategories();
	}
	
	
	@GetMapping("/{categoryId}")
	public ExtendedCategoryResponseDTO  getCategoryById(@PathVariable String categoryId) {
		ExtendedCategoryResponseDTO categoryById = categorService.getCategoryById(categoryId);
		return categoryById;
	}
	@PutMapping("/{categoryId}/update")
	public CategoryRespDTO updateCategory(@PathVariable String categoryId, @RequestBody CategoryReqDTO categoryReqDTO) {
		return categorService.updateCategory(categoryId, categoryReqDTO);
	}
	
	@DeleteMapping("/{categoryId}")
	public String deletCategory(@PathVariable String categoryId) {
		categorService.deleteCategory(categoryId);
		return "Category deleted successfully";
	}
}
