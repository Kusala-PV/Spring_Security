package com.example.security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.security.dto.UserDto;
import com.example.security.dto.UserSummaryDto;
import com.example.security.model.Users;
import com.example.security.repository.UserRepository;



import java.util.List;

import org.modelmapper.ModelMapper; 

@Service
public class UserService {

//	@Autowired
//	private JWTService jwtService;
//
//	@Autowired
//	AuthenticationManager authManager;
//
//	@Autowired
//	private UserRepository repo;
//	
//	@Autowired
//	public ModelMapper mapper;
//
//	private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
//
//	public Users register(Users user) {
//		user.setPassword(encoder.encode(user.getPassword()));
//		repo.save(user);
//		return user;
//	}
//
//	public String verify(Users user) {
//		Authentication authentication = authManager
//				.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
//		if (authentication.isAuthenticated()) {
//			return jwtService.generateToken(user.getUsername());
//		} else {
//			return "fail";
//		}
//	}
//	
//	public Page<Users> getUsers(int page,int size, String sortBy) {
//		Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
//		return repo.findAll(pageable);
//	}
//	
//	public UserDto getUser(int id) {
//		Users user = repo.findById(id)
//					.orElseThrow(() -> new RuntimeException("User not found"));
//		return mapper.map(user, UserDto.class);
//	}
//	// ✅ Search users
//	public List<Users> searchUsers(String name) {
//	    return repo.searchUsers(name);
//	}
//
//	// ✅ Get usernames only
//	public List<String> getUsernames() {
//	    return repo.getAllUsernames();
//	}
//
//	// ✅ Count users
//	public long countUsers() {
//	    return repo.countUsers();
//	}
//
//	// ✅ Get user with orders
//	public Users getUserWithOrders(int id) {
//	    return repo.getUserWithOrders(id);
//	}
//	
//	public List<UserSummaryDto> getUserSummary() {
//		return repo.getUserSummary();
//	}
//	
////	  // 🔥 Cache users list
////    @Cacheable(value = "users", key = "#page + '-' + #size + '-' + #sortBy")
////    public Page<Users> getUsers(int page, int size, String sortBy) {
////
////        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
////        return userRepo.findAll(pageable);
////    }
////    // 🔥 Cache single user
////    @Cacheable(value = "user", key = "#id")
////    public Users getUserById(int id) {
////        return userRepo.findById(id).orElseThrow();
////    }
////
////    // 🔥 Evict cache when user updated
////    @CacheEvict(value = {"users", "user"}, allEntries = true)
////    public Users register(Users user) {
////        return userRepo.save(user);
////    }
////    // 🔥 Cache search
////    @Cacheable(value = "userSearch", key = "#name")
////    public List<Users> searchUsers(String name) {
////        return userRepo.findByUsernameContaining(name);
////    }
////
////    // 🔥 Cache count
////    @Cacheable(value = "userCount")
////    public long countUsers() {
////        return userRepo.count();
////    }
	
	
	
	 @Autowired
	    private JWTService jwtService;

	    @Autowired
	    private AuthenticationManager authManager;

	    @Autowired
	    private UserRepository repo;

	    @Autowired
	    private ModelMapper mapper;

	    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

	    // ✅ Register
	    @CacheEvict(value = {"users", "user"}, allEntries = true)
	    public Users register(Users user) {
	        user.setPassword(encoder.encode(user.getPassword()));
	        return repo.save(user);
	    }

	    // ✅ Login
	    public String verify(Users user) {
	        Authentication authentication = authManager.authenticate(
	                new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword())
	        );

	        if (authentication.isAuthenticated()) {
	            return jwtService.generateToken(user.getUsername());
	        }
	        throw new RuntimeException("Invalid credentials");
	    }

	    // ✅ Pagination + Cache
	    @Cacheable(value = "users", key = "#page + '-' + #size + '-' + #sortBy")
	    public Page<Users> getUsers(int page, int size, String sortBy) {
	        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
	        return repo.findAll(pageable);
	    }

	    // ✅ Get single user
	    @Cacheable(value = "user", key = "#id")
	    public UserDto getUser(int id) {
	        Users user = repo.findById(id)
	                .orElseThrow(() -> new RuntimeException("User not found"));
	        return mapper.map(user, UserDto.class);
	    }

	    // ✅ Search
	    @Cacheable(value = "userSearch", key = "#name")
	    public List<Users> searchUsers(String name) {
	        return repo.searchUsers(name);
	    }

	    // ✅ Count
	    @Cacheable(value = "userCount")
	    public long countUsers() {
	        return repo.countUsers();
	    }

	    public List<String> getUsernames() {
	        return repo.getAllUsernames();
	    }

	    public Users getUserWithOrders(int id) {
	        return repo.getUserWithOrders(id);
	    }

	    public List<UserSummaryDto> getUserSummary() {
	        return repo.getUserSummary();
	    }
}
