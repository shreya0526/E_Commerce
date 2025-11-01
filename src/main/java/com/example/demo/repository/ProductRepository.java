package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entities.Product;


@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

	// it allows partial search like lap that matches laptop
	List<Product>findByNameContainingIgnoreCase(String name);
}
