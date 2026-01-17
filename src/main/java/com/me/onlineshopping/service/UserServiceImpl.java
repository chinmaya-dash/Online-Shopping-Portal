package com.me.onlineshopping.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.me.onlineshopping.repository.UserRepository;

@Service
public class UserServiceImpl {
	@Autowired
	UserRepository userRepository;
	
	public void deleteUserByEmail(String email) {
		userRepository.deleteByEmail(email); 
	}
}
