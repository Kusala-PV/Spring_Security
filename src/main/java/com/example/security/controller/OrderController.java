package com.example.security.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.security.model.Orders;
import com.example.security.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

	  @Autowired
	    private OrderService service;

	    @PostMapping("/{userId}")
	    public Orders createOrder(@PathVariable int userId, @RequestBody Orders order) {
	        return service.createOrder(userId, order);
	    }

	    @GetMapping("/{userId}")
	    public List<Orders> getOrders(@PathVariable int userId) {
	        return service.getOrders(userId);
	    }

	    @DeleteMapping("/{orderId}")
	    public String deleteOrder(@PathVariable int orderId) {
	        service.deleteOrder(orderId);
	        return "Order deleted";
	    }
//	    @GetMapping("/user/{userId}")
//	    public List<Orders> getOrdersByUser(@PathVariable int userId) {
//	        return service.getOrdersByUser(userId);
//	    }

	    // ✅ Latest orders
	    @GetMapping("/latest")
	    public List<Orders> getLatestOrders() {
	        return service.getLatestOrders();
	    }

	    // ✅ Search orders
	    @GetMapping("/search")
	    public List<Orders> searchOrders(@RequestParam String product) {
	        return service.searchOrders(product);
	    }

	    // ✅ Count orders
	    @GetMapping("/count/{userId}")
	    public long countOrders(@PathVariable int userId) {
	        return service.countOrders(userId);
	    }
}
