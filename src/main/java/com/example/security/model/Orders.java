package com.example.security.model;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.*;

@Entity
@Table(name = "orders", indexes = {

	    // 🔥 Composite index (MOST IMPORTANT)
	    @Index(name = "idx_user_created", columnList = "user_id, createdAt"),

	    // 🔍 Optional (only if LIKE 'abc%')
	    @Index(name = "idx_product", columnList = "product")
	})
public class Orders {

	   @Id
	    @GeneratedValue
	    private int id;

	    private String product;

//	    @ManyToOne
//	    @JoinColumn(name = "user_id")
//	    @JsonManagedReference
//	    @JsonBackReference
//	    @JsonIgnore
//	    private Users user;
	    
	    @ManyToOne
	    @JoinColumn(name = "user_id")
	    @JsonBackReference   // ✅ only this
	    private Users user;
	    @JsonFormat(pattern = "dd-MM-yyyy HH:mm:ss")
	    private LocalDateTime createdAt;
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public String getProduct() {
			return product;
		}
		public void setProduct(String product) {
			this.product = product;
		}
		public Users getUser() {
			return user;
		}
		public void setUser(Users user) {
			this.user = user;
		}
		public LocalDateTime getCreatedAt() {
			return createdAt;
		}
		  @PrePersist
		    public void prePersist() {
		        this.createdAt = LocalDateTime.now();
		    }
		public Orders() {
			super();
		}
		public Orders(int id, String product, Users user, LocalDateTime createdAt) {
			super();
			this.id = id;
			this.product = product;
			this.user = user;
			this.createdAt = createdAt;
		}
}
