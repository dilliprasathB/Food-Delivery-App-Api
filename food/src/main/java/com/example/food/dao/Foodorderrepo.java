package com.example.food.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.food.entity.*;
public interface Foodorderrepo extends JpaRepository<Foodorder,Integer> {
	List<Foodorder> findByDeliverpartner_Id(int id);
}
