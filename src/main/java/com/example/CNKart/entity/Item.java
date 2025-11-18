package com.example.CNKart.entity;

import jakarta.persistence.*;
import java.util.*;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "ItemTable")
public class Item {
	public List<ItemReview> getItemReviewList() {
		return itemReviewList;
	}

	public void setItemReviewList(List<ItemReview> itemReviewList) {
		this.itemReviewList = itemReviewList;
	}

	public ItemDetails getItemDetails() {
		return itemDetails;
	}

	public void setItemDetails(ItemDetails itemDetails) {
		this.itemDetails = itemDetails;
	}

	@Column
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	@Column
	private String name;
	@Column
	private String description;

	@OneToOne(cascade=CascadeType.ALL)
	@JsonManagedReference
	private ItemDetails itemDetails;
	
	@OneToMany(cascade=CascadeType.ALL,mappedBy="item")
	@JsonManagedReference
	private List<ItemReview> itemReviewList;

	@ManyToMany(mappedBy="items")//cascade will be none
	@JsonIgnore
	private List<Order> orders;
	public Item() {
	}

	public Item(String name, String description) {
		super();
		this.name = name;
		this.description = description;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getId() {
		return id;
	}

}
