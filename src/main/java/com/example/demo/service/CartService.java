package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Cart;
import com.example.demo.repository.CartRepository;
import com.example.demo.repository.ProductRepository;

@Service
public class CartService {
	@Autowired
	private CartRepository crepo;
	
	@Autowired
	private ProductRepository prepo;
	
	public Cart addToCart(Cart cart) {
		return crepo.save(cart);
	}
}
