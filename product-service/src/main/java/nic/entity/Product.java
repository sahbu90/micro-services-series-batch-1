package nic.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.ManyToAny;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import nic.config.IdGenerator;

@Entity
@NoArgsConstructor
@Getter
@Setter
public class Product {
	@Id
	private String productId;
  
  private String name;
  private String description;
  private Double price;
  private Boolean inStock;
  private Integer stockQuantity;
  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;
  
  @ManyToOne
  @JoinColumn(name = "category_id")
  private Category category;
  
  @PrePersist
  @PreUpdate
  public void updateStcokStatus() {
	  this.inStock = this.stockQuantity != null &&  this.stockQuantity > 0 ;
	  if(this.createdAt == null)
		  this.createdAt = LocalDateTime.now();
	  this.updatedAt = LocalDateTime.now();
	  
	  if(this.productId == null)
		  this.productId = "prod-"+String.format("%05d", IdGenerator.getNextProduct());
  }
  
}
