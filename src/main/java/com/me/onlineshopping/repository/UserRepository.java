package com.me.onlineshopping.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.me.onlineshopping.entity.User;

public interface UserRepository  extends JpaRepository<User, Integer> {
    User findByEmail(String username);
    void deleteByEmail(String email);
}