package com.me.onlineshopping.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.me.onlineshopping.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
	List<Order> findByCustomerEmail(String customerEmail);
}