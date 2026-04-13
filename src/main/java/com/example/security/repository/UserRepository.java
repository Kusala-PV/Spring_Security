package com.example.security.repository;


import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.security.dto.UserSummaryDto;
import com.example.security.model.Users;

public interface UserRepository extends JpaRepository<Users,Integer>{
	
	Users findByUsername(String username);
	
	Page<Users> findAll(Pageable pageable);
	
	@Query("SELECT u FROM Users u WHERE u.username = :username")
	Users getByUsername(@Param("username") String username);
	
//	@Query(value = "SELECT * FROM users WHERE username = :username", nativeQuery = true)
//	Users findUserNative(@Param("username") String username);

//	@Query("SELECT u FROM Users u WHERE u.username LIKE %:name% ORDER BY u.id DESC")
//	List<Users> searchUsers(@Param("name") String name);
	
//	@Query("SELECT u.username AS username FROM Users u")
//	List<UserDTO> getUsernames();
	

    // ✅ LIKE search
    @Query("SELECT u FROM Users u WHERE u.username LIKE %:name%")
    List<Users> searchUsers(@Param("name") String name);

    // ✅ JOIN FETCH (avoid lazy loading issue)
    @Query("SELECT u FROM Users u JOIN FETCH u.orders WHERE u.id = :id")
    Users getUserWithOrders(@Param("id") int id);

	 // ✅ Count users
    @Query("SELECT COUNT(u) FROM Users u")
    long countUsers();

    // ✅ Exists
    boolean existsByUsername(String username);

    // ✅ Projection (only username)
    @Query("SELECT u.username FROM Users u")
    List<String> getAllUsernames();
    
    @Query("SELECT new com.example.security.dto.UserSummaryDto(u.username, COUNT(o)) " +
 	       "FROM Users u LEFT JOIN u.orders o GROUP BY u.username")
 	List<UserSummaryDto> getUserSummary();
}
