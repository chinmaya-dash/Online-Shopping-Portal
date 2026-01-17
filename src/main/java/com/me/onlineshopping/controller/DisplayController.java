package com.me.onlineshopping.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.me.onlineshopping.entity.Customer;
import com.me.onlineshopping.entity.User;
import com.me.onlineshopping.service.CustomerService;
import com.me.onlineshopping.service.ProductCategoryService;
import com.me.onlineshopping.service.UserDetailsServiceImpl;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Controller
public class DisplayController {

	@Autowired
	CustomerService customerService;
	@Autowired
	UserDetailsServiceImpl userService;
	@Autowired
	private ProductCategoryService productCategoryService;

	@GetMapping("/")
	public String landingPage(Model model) {
		model.addAttribute("categories", productCategoryService.getAllProductCategories());
		return "index";
	}

	@GetMapping("/about")
	public String aboutPage() {
		return "about";
	}

	@GetMapping("/login")
	public String loginPage() {
		return "login";
	}

	@GetMapping("/register")
	public String showRegisterPage() {
		return "customer-register";
	}
	
	@GetMapping("/cart")
	public String showCart() {
		return "view-cart";
	}

	@GetMapping("/logout")
	public String logout(HttpServletRequest request, HttpServletResponse response) {
		request.getSession().invalidate();
		return "redirect:/login?logout=true";
	}

	@GetMapping("/home")
	public String showStudentsAttendance(HttpServletRequest request, Model model) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String username = authentication.getName();
		User user = userService.findByEmail(username);

		if (user.getRole().trim().equals("customer")) {
			Customer customer = customerService.getOneCustomerByEmail(username);

			HttpSession session = request.getSession();
			session.setAttribute("customer", customer);

			return "redirect:/customer/customer-home";
		} else {
			List<Customer> customers = customerService.getAllCustomers();
			model.addAttribute("customers", customers);
			return "redirect:/admin/admin-home";
		}
	}
}