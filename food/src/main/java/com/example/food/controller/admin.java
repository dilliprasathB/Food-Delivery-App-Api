package com.example.food.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.food.dao.*;
import com.example.food.entity.*;

@RestController
@RequestMapping("/admin")
public class admin {
	
	@Autowired
	Restaurantrepo rr1;
	
	@Autowired
	Foodorderrepo fo1;
	
	@Autowired
	Fooditemrepo fi1;
	
	@Autowired
	userrepo ur2;
	
	@PostMapping("/addrestaurant")
	public Restaurant get1(@RequestBody Restaurant r) {
		return rr1.save(r);
	}
	@PostMapping("/addfooditem")
	public FoodItem get2(@RequestBody FoodItem fi) {
		return fi1.save(fi);
	}
	@PutMapping("/assigned/{orderid}/{partnerid}")
	public Foodorder get3(@PathVariable int orderid, @PathVariable int partnerid) {
		Foodorder order=fo1.findById(orderid).get();
		User u=ur2.findById(partnerid).get();
		
		order.setDeliverpartner(u);
		order.setStaus(OrderStatus.OUT_OF_DELIVERY);
		return fo1.save(order);
	}
	
	
}
