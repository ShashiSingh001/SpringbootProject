package com.jsp.mainproject.dao;


import org.springframework.stereotype.Repository;

import com.jsp.mainproject.entity.User;
import com.jsp.mainproject.exception.DataNotFoundException;
import com.jsp.mainproject.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class UserDao {

	private final UserRepository userRepository;

	public boolean checkIfExists(Long mobile, String email) {
		return userRepository.existsByMobileOrEmail(mobile, email);
	}
	
	public User findByEmail(String email) {
		return userRepository.findByEmail(email).orElseThrow(()->new DataNotFoundException("Invalid Email"));
	}

	public void saveAdmin(User admin) {
		admin.setRole("ADMIN");
		userRepository.save(admin);
	}
}

