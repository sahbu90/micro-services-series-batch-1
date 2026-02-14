package nic.repo;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import nic.entity.Category;

public interface CategoryRepo extends JpaRepository<Category, String>{

	@Query("""
			SELECT DISTINCT c
			FROM Category c
			LEFT JOIN FETCH c.products
			""")
			List<Category> findAllWithProducts();

}
