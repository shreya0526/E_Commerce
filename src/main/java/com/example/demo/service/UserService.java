package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.entities.User;
import com.example.demo.entities.UserDummy;
import com.example.demo.entities.Role;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.RoleRepository;

@Service
public class UserService {

	
	
	@Autowired
	UserRepository  crepo;
	
	@Autowired
     BCryptPasswordEncoder passwordEncoder;

	 @Autowired
	 RoleRepository roleRepo;
	
	public List<User> getAllCustomers() {
		return crepo.findAll();
	}
	  public User register(User customer) {

	        // Hash password
	        String hashedPassword = passwordEncoder.encode(customer.getPassword());
	        customer.setPassword(hashedPassword);

	        // Fetch CUSTOMER role
	        Role customerRole = roleRepo.findByName("CUSTOMER");

	        // Assign role
	        customer.setRole(customerRole);

	        return crepo.save(customer);
	    }

	    

    public User login(String email, String password) {
        User c = crepo.findByEmail(email);
        if (c != null && passwordEncoder.matches(password, c.getPassword())) {
            return c;
        }
        return null; // invalid credentials
    }

	
	public User getById(long id) {
		User customer=null;
		Optional<User> customers= crepo.findById(id);
				try {
					customer= customers.get();
				} catch (Exception e) {
					customer=null;
				}
				return customer;
	}
	
	 public User update(long id, UserDummy cdummy) {

	        User customer = crepo.findById(id).orElse(null);

	        if (customer != null) {
	            customer.setFirstname(cdummy.getFirstname());
	            customer.setLastname(cdummy.getLastname());
	            customer.setEmail(cdummy.getEmail());
	            customer.setAddress(cdummy.getAddress());
	            customer.setPhonenumber(cdummy.getPhonenumber());

	            // Hash password again only if changed
	            if (cdummy.getPassword() != null && !cdummy.getPassword().isBlank()) {
	                String hashedPassword = passwordEncoder.encode(cdummy.getPassword());
	                customer.setPassword(hashedPassword);
	            }

	            return crepo.save(customer);
	        }

	        return null; 
	    }
//	   public Customer login(String email, String password) {
//	        return crepo.login(email, password).orElse(null);
//	    }
}
