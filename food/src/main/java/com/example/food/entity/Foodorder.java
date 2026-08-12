package com.example.food.entity;

import jakarta.persistence.*;
import java.util.*;

@Entity
public class Foodorder {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	int Id;
	
	@ManyToOne
	User customer;
	
	@ManyToOne
	User deliverpartner;
	
	@ManyToMany
	List<FoodItem> item;
	
	@Enumerated(EnumType.STRING)
	OrderStatus staus;

	public Foodorder() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Foodorder(User customer, User deliverpartner, List<FoodItem> item, OrderStatus staus) {
		super();
		this.customer = customer;
		this.deliverpartner = deliverpartner;
		this.item = item;
		this.staus = staus;
	}

	public int getId() {
		return Id;
	}

	public void setId(int id) {
		Id = id;
	}

	public User getCustomer() {
		return customer;
	}

	public void setCustomer(User customer) {
		this.customer = customer;
	}

	public User getDeliverpartner() {
		return deliverpartner;
	}

	public void setDeliverpartner(User deliverpartner) {
		this.deliverpartner = deliverpartner;
	}

	public List<FoodItem> getItem() {
		return item;
	}

	public void setItem(List<FoodItem> item) {
		this.item = item;
	}

	public OrderStatus getStaus() {
		return staus;
	}

	public void setStaus(OrderStatus staus) {
		this.staus = staus;
	}
	
	
}
