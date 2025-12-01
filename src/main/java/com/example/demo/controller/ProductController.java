package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entities.Product;
import com.example.demo.entities.ProductDummy;
import com.example.demo.service.ProductService;

@RestController
@RequestMapping("/product")
@CrossOrigin(origins = "http://localhost:3000")
public class ProductController {

	
	@Autowired
	ProductService pserv;
	
	@GetMapping("/all") // http://localhost:8080/product/all
	public List<Product> getAllProducts(){
		return pserv.getAll();
	}
	
	@GetMapping("/getOne/{id}")// http://localhost:8080/product/getOne/2
	public Product getOneProduct(@PathVariable Long  id) {
		return pserv.getOneProduct(id);
	}
	
	@PostMapping("/update/{id}")//http://localhost:8080/product/update/2 and write updated data in body
	public Product update( @PathVariable Long id ,@RequestBody ProductDummy pdummy) {
		return pserv.updateProduct(id, pdummy);
	}
	
	@PostMapping("/save")// http://localhost:8080/product/save and in body write new data 
	public Product addNew(@RequestBody Product product) {
		return pserv.addNewProduct(product);
	}
	
	@GetMapping("/search") // http://localhost:8080/product/search?name=laptop
	public List<Product> byName(@RequestParam String name){
		return pserv.searchByName(name);
	}
		
	
}
