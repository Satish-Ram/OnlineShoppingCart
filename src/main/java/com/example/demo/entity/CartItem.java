package com.example.demo.entity;
import jakarta.persistence.*;
@Entity
public class CartItem {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	private Product product;
	
	private int quantity;
}
