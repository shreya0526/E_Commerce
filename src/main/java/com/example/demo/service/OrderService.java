package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entities.Order;
import com.example.demo.entities.OrderStatus;
import com.example.demo.repository.OrderRepository;

@Service
public class OrderService {

	
	@Autowired
	OrderRepository orepo;
	
	public List<Order> getAll(){
		return orepo.findAll();
	}
	
	public Order getById(Long id) {
		Order order = null;
		
		Optional<Order> orders = orepo.findById(id);
		try {
			order = orders.get();
		
		}
		catch(Exception e){
			order = null;
		}
		return order;
	}
	
	public List<Order> getByCustomer(Long customer_id) {
		return orepo.getOrdersByCustomerId(customer_id);
	}
	
	public Order getUpdatedStatus(Long order_id , OrderStatus status) {
	    Optional <Order>orders = orepo.findById(order_id);
	    
	    
	    	Order order = orders.get();
	    	
	    	order.setStatus(status);
	    	 return orepo.save(order);
	    
	  
	}
	public Order cancelOrder(Long order_id) {
	Optional <Order>order = orepo.findById(order_id);
		 Order orders = order.get();
		orders.setStatus(OrderStatus.CANCELLED);// set enum value as cancelled
		return orepo.save(orders);
	}
}
