package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Product;
import com.example.demo.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {
	@Autowired
	private ProductService pservice;
	
	@PostMapping
	public Product addProduct(@RequestBody Product product) {
		return pservice.saveProduct(product);
	}
	
	@GetMapping
	public List<Product> getAllProducts(){
		return pservice.getAllProducts();
	}
	
}
