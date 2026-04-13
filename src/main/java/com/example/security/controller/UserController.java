package com.example.security.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.security.dto.UserDto;
import com.example.security.dto.UserSummaryDto;
import com.example.security.model.Users;
import com.example.security.service.UserService;

@RestController
public class UserController {

	@Autowired
	private UserService service;

	@PostMapping("/register")
	public Users register(@RequestBody Users user) {
		return service.register(user);

	}

	@PostMapping("/login")
	public String login(@RequestBody Users user) {

		return service.verify(user);
	}

	@GetMapping("/users")
	public Page<Users> getUsers(@RequestParam int page, @RequestParam int size, @RequestParam String sortBy) {
		return service.getUsers(page, size, sortBy);
	}

	@GetMapping("/users/{id}")
	public ResponseEntity<UserDto> getUser(@PathVariable int id) {
		return ResponseEntity.ok(service.getUser(id));
	}

	// ✅ Search users
	@GetMapping("/search")
	public List<Users> searchUsers(@RequestParam String name) {
		return service.searchUsers(name);
	}

	// ✅ Count users
	@GetMapping("/count")
	public long countUsers() {
		return service.countUsers();
	}

	// ✅ Get usernames only
	@GetMapping("/usernames")
	public List<String> getUsernames() {
		return service.getUsernames();
	}

	// ✅ Get user with orders
	@GetMapping("/{id}/orders")
	public Users getUserWithOrders(@PathVariable int id) {
		return service.getUserWithOrders(id);
	}

	@GetMapping("/summary")
	public List<UserSummaryDto> getSummary() {
		return service.getUserSummary();
	}
}
