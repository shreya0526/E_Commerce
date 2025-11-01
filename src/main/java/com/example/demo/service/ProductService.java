package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entities.Customer;
import com.example.demo.entities.Product;
import com.example.demo.entities.ProductDummy;
import com.example.demo.repository.ProductRepository;

@Service
public class ProductService {

	
	@Autowired
	ProductRepository prepo;
	
	public Product addNewProduct(Product product) {
		return prepo.save(product);
	}
	
	public Product updateProduct(Long id ,ProductDummy productDummy) {
	   Product product = prepo.findById(id).orElse(null);
	   
	   if (product !=null) {
		   product.setPrice(productDummy.getPrice());
		   product.setQuantity(productDummy.getQuantity());
		   return prepo.save(product);
	   }
	   return null;
	}
	
	public Product getOneProduct(Long id) {
		Product product =null;
		Optional<Product> products= prepo.findById(id);
				try {
					product= products.get();
				}
				catch (Exception e) {
					product=null;
				}
				return product;
	}
	
	public List<Product> getAll(){
		return prepo.findAll();
	}
	
	
	// this is a derived query method from spring data jpa that tells
	// tells to fetch the name contains the given keyword ignoring case diff.
	public List<Product> searchByName(String keyword) {
		return prepo.findByNameContainingIgnoreCase(keyword);
	}
	}

