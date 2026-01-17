package com.me.onlineshopping.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "product")
public class Product {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	@Column(name = "type")
	private String productType;
	@Column(name = "name")
	private String productName;
	@Column(name = "description")
	private String productDescription;
	@Column(name = "product_image")
	private String productImage; 
	@Column(name = "price")
	private double productPrice;
	@Column(name = "quantity")
	private int productQuantity;
}
