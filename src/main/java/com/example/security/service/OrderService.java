package com.example.security.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.example.security.kafka.KafkaProducerService;
import com.example.security.model.Orders;
import com.example.security.model.Users;
import com.example.security.repository.OrderRepository;
import com.example.security.repository.UserRepository;

@Service
public class OrderService {
//	 @Autowired
//	    private UserRepository userRepo;
//	 
//	 @Autowired
//	    private OrderRepository orderRepo;
//
//	    public Orders createOrder(int userId, Orders order) {
//	        Users user = userRepo.findById(userId)
//	                .orElseThrow(() -> new RuntimeException("User not found"));
//
//	        order.setUser(user);
//	        return orderRepo.save(order);
//	    }
//
//	    public List<Orders> getOrders(int userId) {
//	        return userRepo.findById(userId)
//	                .map(Users::getOrders)
//	                .orElseThrow(() -> new RuntimeException("User not found"));
//	    }
//
//	    public void deleteOrder(int orderId) {
//	        orderRepo.deleteById(orderId);
//	    }
//	 // ✅ Get orders by user
//	    public List<Orders> getOrdersByUser(int userId) {
//	        return orderRepo.getOrdersByUser(userId);
//	    }
//
//	    // ✅ Latest orders
//	    public List<Orders> getLatestOrders() {
//	        return orderRepo.getLatestOrders();
//	    }
//
//	    // ✅ Search orders
//	    public List<Orders> searchOrders(String product) {
//	        return orderRepo.searchByProduct(product);
//	    }
//
//	    // ✅ Count orders
//	    public long countOrders(int userId) {
//	        return orderRepo.countOrdersByUser(userId);
//	    }
//	    
//	    // 🔥 Cache orders by user
//	    @Cacheable(value = "orders", key = "#userId + '-' + #page + '-' + #size")
//	    public Page<Orders> getOrdersByUser(int userId, int page, int size) {
//
//	        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
//	        return orderRepo.findByUserId(userId, pageable);
//	    }
//
//	    // 🔥 Cache latest orders
//	    @Cacheable(value = "latestOrders", key = "#page + '-' + #size")
//	    public Page<Orders> getLatestOrders(int page, int size) {
//
//	        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
//	        return orderRepo.findAll(pageable);
//	    }
//
//	    // 🔥 Evict cache when new order added
//	    @CacheEvict(value = {"orders", "latestOrders"}, allEntries = true)
//	    public Orders saveOrder(Orders order) {
//	        return orderRepo.save(order);
//	    }
//
//	    // 🔥 Cache count
//	    @Cacheable(value = "orderCount",x key = "#userId")
//	    public long countOrdersByUser(int userId) {
//	        return orderRepo.countByUserId(userId);
//	    }
	
	
	  @Autowired
	    private UserRepository userRepo;

	  @Autowired
	  private KafkaProducerService kafkaProducer;
	  
	    @Autowired
	    private OrderRepository orderRepo;

	    // ✅ Create order
//	    @CacheEvict(value = {"orders", "latestOrders"}, allEntries = true)
//	    public Orders createOrder(int userId, Orders order) {
//	        Users user = userRepo.findById(userId)
//	                .orElseThrow(() -> new RuntimeException("User not found"));
//
//	        order.setUser(user);
//	        return orderRepo.save(order);
//	    }
	    
	    @CacheEvict(value = {"orders", "latestOrders"}, allEntries = true)
	    public Orders createOrder(int userId, Orders order) {

	        Users user = userRepo.findById(userId)
	                .orElseThrow(() -> new RuntimeException("User not found"));

	        order.setUser(user);

	        // ✅ Save to DB
	        Orders savedOrder = orderRepo.save(order);

	        // 🔥 SEND EVENT TO KAFKA
	        kafkaProducer.sendOrderEvent(savedOrder);

	        return savedOrder;
	    }

	    // ✅ Get orders
	    @Cacheable(value = "orders", key = "#userId")
	    public List<Orders> getOrders(int userId) {
	        return orderRepo.getOrdersByUser(userId);
	    }

	    public void deleteOrder(int orderId) {
	        orderRepo.deleteById(orderId);
	    }

	    // ✅ Latest
	    @Cacheable(value = "latestOrders")
	    public List<Orders> getLatestOrders() {
	        return orderRepo.getLatestOrders();
	    }

	    // ✅ Search
	    public List<Orders> searchOrders(String product) {
	        return orderRepo.searchByProduct(product);
	    }

	    // ✅ Count
	    @Cacheable(value = "orderCount", key = "#userId")
	    public long countOrders(int userId) {
	        return orderRepo.countOrdersByUser(userId);
	    }
}
