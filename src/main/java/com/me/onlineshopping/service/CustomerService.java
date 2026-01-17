package com.me.onlineshopping.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.me.onlineshopping.entity.Customer;
import com.me.onlineshopping.repository.CustomerRepository;


@Service
public class CustomerService {
	@Autowired
	CustomerRepository customerRepository;
	
	public Integer saveCustomer(Customer customer) {
		Customer c = customerRepository.save(customer);
		Integer id = c.getId();
		return id;
	}
	
	public List<Customer> getAllCustomers() {
		List<Customer> customer = customerRepository.findAll();
		return customer;
	}
	
	public void deleteCustomerById(Integer id) {
		customerRepository.deleteById(id);
	}
	@Transactional
	public void deleteCustomerByEmail(String email) {
		customerRepository.deleteByEmail(email);
	}
	
	public Customer getOneCustomer(Integer id) {
		Optional<Customer> customer = customerRepository.findById(id);
		return customer.get();
	}

	public Integer updateCustomer(Customer customer) {
		Customer c = customerRepository.save(customer);
		Integer customerId = c.getId();
		return customerId;
	}

	public Customer getOneCustomerByEmail(String username) {
		return customerRepository.findByEmail(username);
	}
}
