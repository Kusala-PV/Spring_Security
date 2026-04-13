package com.example.security.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.security.model.Orders;

@Service
public class KafkaConsumerService {

	 @KafkaListener(topics = "order-topic", groupId = "group-1")
	    public void consume(Orders order) {

	        System.out.println("📥 Received from Kafka: " + order);

	        // 🔥 Simulate async tasks
	        sendEmail(order);
	        updateInventory(order);
	        logAudit(order);
	    }

	    private void sendEmail(Orders order) {
	        System.out.println("📧 Email sent for order: " + order.getId());
	    }

	    private void updateInventory(Orders order) {
	        System.out.println("📦 Inventory updated for: " + order.getProduct());
	    }

	    private void logAudit(Orders order) {
	        System.out.println("📝 Audit log created for order: " + order.getId());
	    }
}
