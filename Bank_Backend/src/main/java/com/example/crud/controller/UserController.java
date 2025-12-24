package com.example.crud.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.crud.Entity.User;
import com.example.crud.service.UserService;


@RestController
@RequestMapping("/api/users")
public class UserController {
	
	@Autowired
	UserService userService;

	@GetMapping("/me")
	public User me(Authentication authentication) {
		return userService.findByUsername(authentication.getName());
	}

}
