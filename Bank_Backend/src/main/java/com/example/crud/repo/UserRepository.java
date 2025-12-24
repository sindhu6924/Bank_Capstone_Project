package com.example.crud.repo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.crud.Entity.User;

@Repository
public interface UserRepository extends MongoRepository<User, String>{
	User findByUsername(String username);
}
