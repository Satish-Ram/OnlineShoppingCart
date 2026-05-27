package com.example.demo.entity;

import java.util.List;

import jakarta.persistence.*;

@Entity
public class Cart {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@OneToOne
	private User user;
	
	@OneToMany(cascade=CascadeType.ALL)
	private List<CartItem> items;
	
	
}
