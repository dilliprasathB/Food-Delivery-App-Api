package com.example.food.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.*;

import com.example.food.dao.userrepo;
import com.example.food.entity.*;

@RestController
@RequestMapping("/auth")
public class userlogin {
	
	@Autowired
	userrepo ur1;
	
	@Autowired
	PasswordEncoder a;
	
	@PostMapping("/register")
	public User registore(@RequestBody User u) {
		u.setPassword(a.encode(u.getPassword()));
		return ur1.save(u);
	}
	
}
