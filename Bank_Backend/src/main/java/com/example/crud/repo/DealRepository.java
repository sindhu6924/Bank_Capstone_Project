package com.example.crud.repo;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.crud.Entity.Deal;

public interface DealRepository extends MongoRepository<Deal, String>{
	List<Deal> findByCreatedBy(String username);
}
