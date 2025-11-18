package com.example.CNKart.entity;

import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name="orders")
public class Order {
	public String getOrderType() {
		return orderType;
	}

	public void setOrderType(String orderType) {
		this.orderType = orderType;
	}

	public List<Item> getItems() {
		return items;
	}

	public void setItems(List<Item> item) {
		this.items = item;
	}

	public int getId() {
		return id;
	}

	@Id
	@Column
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column
	private String orderType;

	public Order(String orderType) {
		super();
		this.orderType = orderType;
	}

	@ManyToMany(cascade = { CascadeType.REFRESH, CascadeType.PERSIST, CascadeType.MERGE, }) // if the id already exists
																							// it all will point to that
																							// id-ed item only so it is
																							// optional to give cascade
																							// here even if given like
																							// this no problem but
																							// remove is stritctly a NO
																							// as it cause item to be
																							// deleted entirely if the
																							// order is deleted

	@JoinTable(name = "order_item", joinColumns = @JoinColumn(name = "order_id"), inverseJoinColumns = @JoinColumn(name = "item_id"))
//	@JoinColumn(name = "item_id")//joincolumn with many tomany is an error ,instead it should be inside jointable only
	private List<Item> items =new ArrayList<>();

	public Order() {
	}
}
