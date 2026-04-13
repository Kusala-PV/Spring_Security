package com.example.security.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.*;

@Entity
@Table(name = "users", indexes = {
	    @Index(name = "idx_username", columnList = "username")
	})
public class Users {
	@Id
	private int id;
	private String username;
	private String password;
	
	  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	  @JsonManagedReference
	    private List<Orders> orders;
	  
	  private String role; // ADMIN / USER

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Users(int id, String username, String password, List<Orders> orders) {
		super();
		this.id = id;
		this.username = username;
		this.password = password;
		this.orders = orders;
	}

	public List<Orders> getOrders() {
		return orders;
	}

	public void setOrders(List<Orders> orders) {
		this.orders = orders;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Users(int id, String username, String password) {
		super();
		this.id = id;
		this.username = username;
		this.password = password;
	}

	public Users() {
		super();
	}

}
