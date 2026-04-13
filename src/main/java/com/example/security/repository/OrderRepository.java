package com.example.security.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
//
//import com.example.security.dto.UserSummaryDto;
import com.example.security.model.Orders;

public interface OrderRepository extends JpaRepository<Orders, Integer> {

	 // ✅ Get orders by user
    @Query("SELECT o FROM Orders o WHERE o.user.id = :userId")
    List<Orders> getOrdersByUser(@Param("userId") int userId);

    // ✅ Latest orders
    @Query("SELECT o FROM Orders o ORDER BY o.createdAt DESC")
    List<Orders> getLatestOrders();

    // ✅ Filter by product
    @Query("SELECT o FROM Orders o WHERE o.product LIKE :product%")
    List<Orders> searchByProduct(@Param("product") String product);

    // ✅ Count orders per user
    @Query("SELECT COUNT(o) FROM Orders o WHERE o.user.id = :userId")
    long countOrdersByUser(@Param("userId") int userId);
    
    
    Page<Orders> findByUserId(int userId, Pageable pageable);

    long countByUserId(int userId);
    
}
