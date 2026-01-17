package com.me.onlineshopping.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.me.onlineshopping.entity.Customer;
import com.me.onlineshopping.entity.User;
import com.me.onlineshopping.model.CustomerModel;
import com.me.onlineshopping.service.CustomerService;
import com.me.onlineshopping.service.UserDetailsServiceImpl;

@Controller
@RequestMapping("customer")
public class CustomerController {
	@Autowired
	CustomerService customerService;
	@Autowired
	UserDetailsServiceImpl userService;
	@Autowired
	PasswordEncoder passwordEncoder;

	@PostMapping("/create")
	public String registerCustomer(@ModelAttribute CustomerModel customerModel, Model model) {

		Customer customer = new Customer();
		customer.setFirstName(customerModel.getFirstName());
		customer.setLastName(customerModel.getLastName());
		customer.setEmail(customerModel.getEmail());
		customer.setMobileNo(customerModel.getMobileNo());

		User user = new User();
		user.setEmail(customerModel.getEmail());
		user.setPassword(passwordEncoder.encode(customerModel.getPassword()));
		user.setRole("customer");

		customerService.saveCustomer(customer);
		userService.saveUser(user);

		String message = "Student Registered Successfully";
		model.addAttribute("message", message);

		return "customer-register";
	}

	@GetMapping("/show")
	public String displayCustomers(Model model) {
		List<Customer> customers = customerService.getAllCustomers();
		model.addAttribute("customers", customers);
		return "customer-show";
	}

	@GetMapping("/customer-home")
	public String customerHomePage(Model model) {
		List<Customer> customers = customerService.getAllCustomers();
		model.addAttribute("customers", customers);
		return "customer-home";
	}
	
	@GetMapping("/order-by-email")
	public String orderByEmail(Model model) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String username = authentication.getName();
		model.addAttribute("username",username);
		return "orders-by-email";
	}
}
