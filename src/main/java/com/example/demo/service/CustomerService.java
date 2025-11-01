package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.entities.Customer;
import com.example.demo.entities.CustomerDummy;
import com.example.demo.repository.CustomerRepository;

@Service
public class CustomerService {

	
	
	@Autowired
	CustomerRepository  crepo;
	
	@Autowired
     BCryptPasswordEncoder passwordEncoder;

	
	public List<Customer> getAllCustomers() {
		return crepo.findAll();
	}
	public Customer register(Customer customer) {
        // Hash the password before saving
        String hashedPassword = passwordEncoder.encode(customer.getPassword());
        customer.setPassword(hashedPassword);
        return crepo.save(customer);
    }

    public Customer login(String email, String password) {
        Customer c = crepo.findByEmail(email);
        if (c != null && passwordEncoder.matches(password, c.getPassword())) {
            return c;
        }
        return null; // invalid credentials
    }

	
	public Customer getById(long id) {
		Customer customer=null;
		Optional<Customer> customers= crepo.findById(id);
				try {
					customer= customers.get();
				} catch (Exception e) {
					customer=null;
				}
				return customer;
	}
	
	public Customer update(long id, CustomerDummy cdummy) {
	    // Find the existing customer by ID
	    Customer customer = crepo.findById(id).orElse(null);

	    if (customer != null) {
	        
	    	customer .setFirstname(cdummy.getFirstname());
	    	customer .setLastname(cdummy.getLastname());
	    	customer .setEmail(cdummy.getEmail());
	    	customer .setPassword(cdummy.getPassword());
	    	customer .setAddress(cdummy.getAddress());
	    	customer .setPhonenumber(cdummy.getPhonenumber());

	       
	        return crepo.save(customer );
	    }

	    
	    return null; // if customer not found
	}

//	   public Customer login(String email, String password) {
//	        return crepo.login(email, password).orElse(null);
//	    }
}
