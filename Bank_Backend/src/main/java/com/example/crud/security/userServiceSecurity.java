package com.example.crud.security;

import java.util.Collections;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.example.crud.Entity.User;
import com.example.crud.controller.AuthController;
import com.example.crud.repo.UserRepository;


@Service
public class userServiceSecurity implements UserDetailsService{
	

	private final UserRepository userRepository;
	
	public userServiceSecurity(UserRepository userRepository) {
		
		this.userRepository=userRepository;
		
		
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User user=userRepository.findByUsername(username);
		if(user==null) {
			throw new UsernameNotFoundException("User not found: " + username);
		}
		return new org.springframework.security.core.userdetails.User(user.getUsername(), user.getPassword(), Collections.singleton(new SimpleGrantedAuthority(user.getRole())));
	}

}
