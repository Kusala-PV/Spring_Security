package com.example.security.scheduler;

import java.util.Arrays;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.security.model.Users;
import com.example.security.repository.UserRepository;

@Configuration
public class UserDataInitializer {
	@Bean
	@Order(1)
	CommandLineRunner initUsers(UserRepository userRepo) {
	    return args -> {

	        if (userRepo.count() == 0) {

	            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

	            Users user1 = new Users();
	            user1.setId(1);
	            user1.setUsername("john");
	            user1.setPassword(encoder.encode("1234"));
	            user1.setRole("USER");

	            Users user2 = new Users();
	            user2.setId(2);
	            user2.setUsername("admin");
	            user2.setPassword(encoder.encode("admin123"));
	            user2.setRole("ADMIN");

	            userRepo.saveAll(Arrays.asList(user1, user2));

	            System.out.println("✅ Users initialized");
	        }
	    };
        }
	@Bean
	public PasswordEncoder passwordEncoder() {
	    return new BCryptPasswordEncoder();
	}
}
