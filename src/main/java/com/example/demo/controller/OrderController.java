package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entities.Order;
import com.example.demo.entities.OrderStatus;
import com.example.demo.service.OrderService;

@RestController
@RequestMapping("/order")
@CrossOrigin(origins = "http://localhost:3000")
public class OrderController {

	
	@Autowired
	OrderService oserv;
	
	@GetMapping("/all")
	public List<Order> getAllOrder(){
		return oserv.getAll();
	}
	
	
	@GetMapping("/customer/{customer_id}")
	public List<Order>  getAllCustomer(@PathVariable Long  customer_id){
		return oserv.getByCustomer(customer_id);
	}
	
	@PutMapping("/status/{order_id}")
	public Order updateOrderStatus(@PathVariable Long order_id , @RequestParam("status") OrderStatus status) {
		return oserv.getUpdatedStatus(order_id, status);
	}
	
	@PutMapping("/cancel/{order_id}")
	public Order cancelOrder(@PathVariable Long order_id) {
		return oserv.cancelOrder(order_id);
	}
}
