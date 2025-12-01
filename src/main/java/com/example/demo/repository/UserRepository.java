package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.entities.User;


@Repository
public interface UserRepository extends JpaRepository<User, Long> {

//	
//	  @Query("SELECT c FROM Customer c WHERE c.email = :email AND c.password = :password")
//	    Optional<Customer> login(@Param("email") String email, @Param("password") String password);
	
	 User findByEmail(String email);
	}
