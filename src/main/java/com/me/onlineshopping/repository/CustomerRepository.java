package com.me.onlineshopping.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.me.onlineshopping.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
	Customer findByEmail(String email);
	void deleteByEmail(String email);
}