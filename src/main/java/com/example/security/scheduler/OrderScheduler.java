package com.example.security.scheduler;

import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.example.security.model.Orders;
import com.example.security.repository.OrderRepository;
import com.example.security.repository.UserRepository;
import com.example.security.service.EmailService;

@Component
public class OrderScheduler {

//	 private static final Logger log = LoggerFactory.getLogger(OrderScheduler.class);
//
//	    @Autowired
//	    private OrderRepository orderRepo;
//
//	    @Autowired
//	    private UserRepository userRepo;
//
//	    // 🔥 1. Every 1 minute → Check total orders
//	    @Scheduled(cron = "0 * * * * *")
//	    public void checkOrdersCount() {
//
//	        long count = orderRepo.count();
//
//	        if (count > 0) {
//	            log.info("📊 Total Orders: {} at {}", count, LocalDateTime.now());
//	        } else {
//	            log.info("⚠️ No orders found");
//	        }
//	    }
//
//	    // 🔥 2. Every 2 minutes → Get latest orders (index optimized)
//	    @Scheduled(cron = "0 */2 * * * *")
//	    public void fetchLatestOrders() {
//
//	        Pageable pageable = PageRequest.of(0, 5, Sort.by("createdAt").descending());
//
//	        Page<Orders> page = orderRepo.findAll(pageable);
//
//	        if (!page.isEmpty()) {
//	            log.info("🔥 Latest Orders:");
//	            page.forEach(o -> log.info("Order: {} - {}", o.getId(), o.getProduct()));
//	        }
//	    }
//
//	    // 🔥 3. Every 5 minutes → User count check
//	    @Scheduled(cron = "0 */5 * * * *")
//	    public void checkUsers() {
//
//	        long users = userRepo.count();
//
//	        log.info("👤 Total Users: {}", users);
//	    }
//
//	    // 🔥 4. Cleanup job (older than 10 mins)
//	    @Scheduled(cron = "0 */3 * * * *")
//	    public void cleanupOldOrders() {
//
//	        Pageable pageable = PageRequest.of(0, 20);
//
//	        Page<Orders> orders = orderRepo.findAll(pageable);
//
//	        orders.forEach(order -> {
//	            if (order.getCreatedAt() != null &&
//	                order.getCreatedAt().isBefore(LocalDateTime.now().minusMinutes(10))) {
//
//	                log.info("🗑 Old Order Found: {}", order.getId());
//
//	                // 👉 Uncomment if needed
//	                // orderRepo.delete(order);
//	            }
//	        });
//	    }
	
	
//	 @Autowired
//	    private OrderRepository orderRepo;
//
//	    @Autowired
//	    private EmailService emailService;
//
//	    @Value("${app.admin.email}")
//	    private String ADMIN_EMAIL;
////	    private final String ADMIN_EMAIL = "your-email@gmail.com";
//
//	    // 🔥 1. Order count alert
//	    @Scheduled(cron = "0 * * * * *")
//	    public void checkOrdersCount() {
//
//	        long count = orderRepo.count();
//
//	        String msg = "Order count: " + count + " at " + LocalDateTime.now();
//
//	        emailService.sendEmail(
//	                ADMIN_EMAIL,
//	                "📊 Order Count Update",
//	                msg
//	        );
//	    }
//
//	    // 🔥 2. Latest orders alert
//	    @Scheduled(cron = "0 */2 * * * *")
//	    public void latestOrdersAlert() {
//
//	        Pageable pageable = PageRequest.of(0, 3, Sort.by("createdAt").descending());
//
//	        Page<Orders> page = orderRepo.findAll(pageable);
//
//	        if (!page.isEmpty()) {
//
//	            StringBuilder body = new StringBuilder("Latest Orders:\n");
//
//	            page.forEach(o ->
//	                body.append("ID: ")
//	                    .append(o.getId())
//	                    .append(", Product: ")
//	                    .append(o.getProduct())
//	                    .append("\n")
//	            );
//
//	            emailService.sendEmail(
//	                    ADMIN_EMAIL,
//	                    "🔥 Latest Orders Alert",
//	                    body.toString()
//	            );
//	        }
//	    }
//
//	    // 🔥 3. Error-safe job with alert
//	    @Scheduled(cron = "0 */3 * * * *")
//	    public void safeJob() {
//
//	        try {
//	            long count = orderRepo.count();
//
//	            if (count == 0) {
//	                emailService.sendEmail(
//	                        ADMIN_EMAIL,
//	                        "⚠️ Warning: No Orders",
//	                        "No orders found in system"
//	                );
//	            }
//
//	        } catch (Exception e) {
//
//	            emailService.sendEmail(
//	                    ADMIN_EMAIL,
//	                    "❌ Scheduler Error",
//	                    "Error: " + e.getMessage()
//	            );
//	        }
//	    }
	
//	@Autowired
//	private KafkaProducerService kafkaProducer;
//
//	@Scheduled(cron = "0 * * * * *")
//	public void checkOrdersCount() {
//
//	    long count = orderRepo.count();
//
//	    String msg = "Order count: " + count;
//
//	    // 🔥 Send to Kafka instead of direct email
//	    kafkaProducer.sendOrderEvent(msg);
//	}
}
