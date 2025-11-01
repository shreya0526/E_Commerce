package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entities.Customer;
import com.example.demo.entities.CustomerDummy;
import com.example.demo.service.CustomerService;

@RestController
@RequestMapping("/customer")
public class CustomerController {

	@Autowired
	CustomerService cserv;
	
	
	@GetMapping("/all")
	public List<Customer> getAll() {
		return cserv.getAllCustomers();
	}
	
	
	@PostMapping("/register")
	public Customer register(@RequestBody Customer customer) {
		return cserv.register(customer);
	}
	
	@GetMapping("/getone")
	public Customer getOneCustomer(@RequestParam("id") long id) {
		return cserv.getById(id);
	}
	
	@PostMapping("/update")
	public Customer updateCustomer(@RequestParam long id, @RequestBody CustomerDummy cdummy) {
           return cserv.update(id, cdummy);
	}

	@PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Customer customer) { // ResponseEntity<?> can return any type of result customer or string.
        Customer existingCustomer = cserv.login(customer.getEmail(), customer.getPassword());
        if (existingCustomer != null) {
            existingCustomer.setPassword(null); // hide hashed password before returning
            return ResponseEntity.ok(existingCustomer);
        } else {
            return ResponseEntity.status(401).body("Invalid email or password");
        }
    }

}
