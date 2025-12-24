package com.example.crud.Entity;

import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
public class Auth {
	private String username;
	private String password;

}
