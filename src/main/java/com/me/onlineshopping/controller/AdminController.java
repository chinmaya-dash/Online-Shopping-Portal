package com.me.onlineshopping.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.me.onlineshopping.entity.Customer;
import com.me.onlineshopping.service.CustomerService;
import com.me.onlineshopping.service.UserServiceImpl;

@Controller
@RequestMapping("/admin")
public class AdminController {

	@Autowired
	CustomerService customerService;
	@Autowired
	UserServiceImpl userServiceImpl;
	
	@GetMapping("/admin-home")
	public String AdminHomePage(Model model) {
		return "admin-home";
	}

	@GetMapping("/show-customer")
	public String showStudent(Model model) {
		List<Customer> customers = customerService.getAllCustomers();
		model.addAttribute("customers", customers);
		return "show-customer";
	}

	@GetMapping("/customer-edit/{id}")
	public String editProductForm(@PathVariable("id") Integer id, Model model) {
		model.addAttribute("customer", customerService.getOneCustomer(id));
		return "edit-customer";
	}

	@PostMapping("/customer-update/{id}")
	public String updateCustomer(@PathVariable("id") Integer id, Customer customer) {
		customer.setId(id);
		customerService.saveCustomer(customer);
		return "redirect:/admin/show-customer";
	}

	@GetMapping("/customer-delete/{id}")
	public String deleteCustomer(@PathVariable("id") Integer id) throws IOException {
		String email = customerService.getOneCustomer(id).getEmail();
		customerService.deleteCustomerById(id);
		userServiceImpl.deleteUserByEmail(email);
		
		return "redirect:/admin/show-customer";
	}
	
	@GetMapping("/display-orders")
	public String displayOrders(Model model) {
		return "display-orders";
	}
	
}