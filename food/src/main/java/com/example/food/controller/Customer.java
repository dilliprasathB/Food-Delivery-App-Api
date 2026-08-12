package com.example.food.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

import com.example.food.dao.*;
import com.example.food.entity.*;

@RestController
@RequestMapping("/customer")
public class Customer {

	@Autowired
	Foodorderrepo fo2;
	
	@Autowired
	Fooditemrepo fi2;
	
	@Autowired
	userrepo ur3;
	
	@GetMapping("/foods")
	public List<FoodItem> get4(){
		return fi2.findAll();
	}
	
	@PostMapping("/order/{customerid}")
	public Foodorder get5(@PathVariable int customerid,@RequestBody List<Integer> foodids)
	{
		Foodorder order1=new Foodorder();
		order1.setCustomer(ur3.findById(customerid).get());
		order1.setItem(fi2.findAllById(foodids));
		
		order1.setStaus(OrderStatus.PLACED);
		return fo2.save(order1);
	}
	
}
