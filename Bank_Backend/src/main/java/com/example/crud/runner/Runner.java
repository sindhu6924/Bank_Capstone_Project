package com.example.crud.runner;

import java.time.Instant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.crud.Entity.User;
import com.example.crud.repo.UserRepository;


public class Runner implements CommandLineRunner{

	@Autowired
	UserRepository userrepository;
	
	@Override
	public void run(String... args) {
		User u=User.builder().username("john").password("john123").email("john@123").role("User").active(true).createdAt(Instant.now()).build();
		userrepository.save(u);
		
	}

}
