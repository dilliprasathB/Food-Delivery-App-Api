package com.example.food.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;


import com.example.food.entity.*;
import com.example.food.dao.*;

@RestController
@RequestMapping("/deliver")
public class deliverycontroller {

	@Autowired
	Foodorderrepo fo3;
	
	@GetMapping("/orderlist/{partnerid}")
	public List<Foodorder> get6(@PathVariable int partnerid){
		return fo3.findByDeliverpartner_Id(partnerid);
	}
	
	@PutMapping("/status/{orderid}")
	public Foodorder get7(@PathVariable int orderid) {
		Foodorder o=fo3.findById(orderid).get();
		o.setStaus(OrderStatus.DELIVERED);
		
		return fo3.save(o);
	}
}
