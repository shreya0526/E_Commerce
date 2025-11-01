package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.entities.Customer;


@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

//	
//	  @Query("SELECT c FROM Customer c WHERE c.email = :email AND c.password = :password")
//	    Optional<Customer> login(@Param("email") String email, @Param("password") String password);
	
	 Customer findByEmail(String email);
	}
