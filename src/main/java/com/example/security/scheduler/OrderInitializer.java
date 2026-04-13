package com.example.security.scheduler;

import java.util.Arrays;
import java.util.Optional;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;

import com.example.security.model.Orders;
import com.example.security.model.Users;
import com.example.security.repository.OrderRepository;
import com.example.security.repository.UserRepository;

@Configuration
public class OrderInitializer {

	 @Bean
	    @Order(2) // 🔥 Runs AFTER users
	    CommandLineRunner initOrders(UserRepository userRepo, OrderRepository orderRepo) {
	        return args -> {

	            // ✅ Condition 1: Only run if no orders exist
	            if (orderRepo.count() == 0) {

	                Optional<Users> userOpt = userRepo.findById(1);

	                if (userOpt.isPresent()) {

	                    Users user = userOpt.get();

	                    Orders o1 = new Orders();
	                    o1.setProduct("Laptop");
	                    o1.setUser(user);

	                    Orders o2 = new Orders();
	                    o2.setProduct("Mobile");
	                    o2.setUser(user);

	                    Orders o3 = new Orders();
	                    o3.setProduct("Tablet");
	                    o3.setUser(user);

	                    orderRepo.saveAll(Arrays.asList(o1, o2, o3));

	                    System.out.println("✅ Orders initialized");
	                } else {
	                    System.out.println("❌ User not found, skipping order creation");
	                }

	            } else {
	                System.out.println("⚠️ Orders already exist, skipping...");
	            }
	        };
	    }
}

//@Component
//public class OrderScheduler {
//
//    @Autowired
//    private OrderRepository orderRepo;
//
//    @Autowired
//    private UserRepository userRepo;
//
//    // 🔥 1. Run every 10 seconds
//    @Scheduled(fixedRate = 10000)
//    public void checkTotalOrders() {
//        long count = orderRepo.count();
//        System.out.println("📊 Total Orders: " + count + " at " + LocalDateTime.now());
//    }
//
//    // 🔥 2. Run every 30 seconds (after previous completes)
//    @Scheduled(fixedDelay = 30000)
//    public void checkUsers() {
//        long userCount = userRepo.count();
//        System.out.println("👤 Total Users: " + userCount);
//    }
//
//    // 🔥 3. CRON JOB (Every minute)
//    @Scheduled(cron = "0 * * * * *")
//    public void latestOrdersCheck() {
//
//        List<Orders> orders = orderRepo.findAll();
//
//        if (!orders.isEmpty()) {
//            System.out.println("🔥 Latest Orders Check Running...");
//        }
//    }
//
//    // 🔥 4. CLEANUP JOB (Example condition-based)
//    @Scheduled(cron = "0 */2 * * * *") // every 2 mins
//    public void cleanupOldOrders() {
//
//        List<Orders> orders = orderRepo.findAll();
//
//        for (Orders order : orders) {
//            if (order.getCreatedAt() != null &&
//                order.getCreatedAt().isBefore(LocalDateTime.now().minusMinutes(10))) {
//
//                System.out.println("🗑 Old Order Found: " + order.getId());
//                // 👉 you can delete or archive
//                // orderRepo.delete(order);
//            }
//        }
//    }
//}
