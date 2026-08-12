package com.example.food.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.food.entity.*;

public interface Fooditemrepo extends JpaRepository<FoodItem,Integer>{

}
