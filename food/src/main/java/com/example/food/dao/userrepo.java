package com.example.food.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.food.entity.*;


public interface userrepo extends JpaRepository<User,Integer> {

	Optional<User> findByName(String name);
	
}
