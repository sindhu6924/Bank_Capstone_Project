package com.example.crud.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.example.crud.Entity.User;
import com.example.crud.repo.UserRepository;

public class CustomerUserDetailsService {
	@Autowired
	private UserRepository userRepository;

	public UserDetails loadUserByUsername(String username) {

		User user = userRepository.findByUsername(username);

		if (user == null || !user.isActive()) {
			throw new UsernameNotFoundException("User not found");
		}

		return org.springframework.security.core.userdetails.User.withUsername(user.getUsername())
				.password(user.getPassword()) // BCrypt password
				.roles(user.getRole().replace("ROLE_", "")).build();
	}

}
