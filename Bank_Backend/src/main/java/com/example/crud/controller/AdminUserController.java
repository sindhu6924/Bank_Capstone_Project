package com.example.crud.controller;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.crud.Entity.User;
import com.example.crud.service.UserService;

@RestController
@RequestMapping("/api/admin/users")
@CrossOrigin(origins = "http://localhost:4200")
public class AdminUserController {
	
	@Autowired
    UserService userService;
	
	@PostMapping
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }
	
	@PutMapping("/{id}/status")
	@PreAuthorize("hasRole('ADMIN')")
	public User updateStatus(
	        @PathVariable String id,
	        @RequestBody Map<String, Boolean> body) {

	    return userService.updateUserStatus(id, body.get("active"));
	}
	
	@GetMapping
//	@PreAuthorize("hasRole('ADMIN')")
	public List<User> getAllUsers() {
	    return userService.getAllUsers();
	}
	
	@PutMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public User updateUser(
	        @PathVariable String id,
	        @RequestBody User updatedUser) {

	    return userService.updateUser(id, updatedUser);
	}
	
	@DeleteMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public void deleteUser(@PathVariable String id) {
	    userService.deleteUserById(id);
	}



}
