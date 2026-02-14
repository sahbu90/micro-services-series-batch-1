package nic.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import nic.config.IdGenerator;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Category {
	@Id
	private String categoryId;//cat-00001
	private String name;
	private String description;
	
//	@OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
//	private List<Product> products;
    
	@OneToMany(mappedBy = "category", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<Product> products;

	@PrePersist
	public void generateId() {
		if(this.categoryId == null)
			this.categoryId = "cat-"+String.format("%05d", IdGenerator.getNextCategory());
	}
}
