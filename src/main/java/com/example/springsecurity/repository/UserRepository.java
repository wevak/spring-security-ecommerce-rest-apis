package com.example.springsecurity.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.springsecurity.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
	User findByUsername(String username);
//	User findByEmail(String email);
}
