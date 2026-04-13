package com.example.security.kafka;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

	
	 private static final String TOPIC = "order-topic";

	    @Autowired
	    private KafkaTemplate<String, Object> kafkaTemplate;

	    public void sendOrderEvent(Object data) {
	        kafkaTemplate.send(TOPIC, data);
	        System.out.println("📤 Sent to Kafka: " + data);
	    }
}
