package com.example.crud.service;

import java.time.Instant;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.crud.Entity.User;
import com.example.crud.repo.UserRepository;

@Service
public class UserService {
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	
	public User findByUsername(String name) {
		return userRepository.findByUsername(name);
	}
	
	public User addData(User user) {
		String rawPassword = "password123";
		String encodedPassword = passwordEncoder.encode(rawPassword);
		user.setPassword(encodedPassword );
		user.setCreatedAt(Instant.now());
		return userRepository.save(user);
	}
	
	public User createUser(User user) {
	    user.setPassword(passwordEncoder.encode(user.getPassword()));
	    user.setActive(true);
	    user.setCreatedAt(Instant.now());
	    user.setRole("ROLE_" + user.getRole());
	    return userRepository.save(user);
	}
	
	public User updateUserStatus(String id, boolean active) {
	    User user = userRepository.findById(id)
	            .orElseThrow(() -> new RuntimeException("User not found"));

	    user.setActive(active);
	    return userRepository.save(user);
	}
	
	
	public List<User> getAllUsers() {
	    return userRepository.findAll();
	}
	
	public User updateUser(String id, User updatedUser) {
	    User existingUser = userRepository.findById(id)
	            .orElseThrow(() -> new RuntimeException("User not found"));

	    existingUser.setUsername(updatedUser.getUsername());
	    existingUser.setEmail(updatedUser.getEmail());
	    if (updatedUser.getPassword() != null && !updatedUser.getPassword().isEmpty()) {
	        existingUser.setPassword(passwordEncoder.encode(updatedUser.getPassword())); // encrypt if needed
	    }
	    existingUser.setRole(updatedUser.getRole());
	    existingUser.setActive(updatedUser.isActive());

	    return userRepository.save(existingUser);
	}
	
	public void deleteUserById(String id) {
	    userRepository.deleteById(id);
	}




}
