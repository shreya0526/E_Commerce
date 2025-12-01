package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entities.User;
import com.example.demo.entities.UserDummy;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {

	@Autowired
	UserService cserv;
	
	
	@GetMapping("/all")
	public List<User> getAll() {
		return cserv.getAllCustomers();
	}
	
	
	@PostMapping("/register")
	public User register(@RequestBody User customer) {
		return cserv.register(customer);
	}
	
	@GetMapping("/getone")
	public User getOneCustomer(@RequestParam("id") long id) {
		return cserv.getById(id);
	}
	
	@PostMapping("/update")
	public User updateCustomer(@RequestParam long id, @RequestBody UserDummy cdummy) {
           return cserv.update(id, cdummy);
	}

	@PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User customer) { // ResponseEntity<?> can return any type of result customer or string.
        User existingCustomer = cserv.login(customer.getEmail(), customer.getPassword());
        if (existingCustomer != null) {
            existingCustomer.setPassword(null); // hide hashed password before returning
            return ResponseEntity.ok(existingCustomer);
        } else {
            return ResponseEntity.status(401).body("Invalid email or password");
        }
    }

}
