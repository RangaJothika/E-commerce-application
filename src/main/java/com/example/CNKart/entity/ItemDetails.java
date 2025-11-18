package com.example.CNKart.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;

@Entity
@Table(name = "itemdetails")
public class ItemDetails {
	public ItemDetails(String brand, String color, double price, String category) {
		super();
		this.brand = brand;
		this.color = color;
		this.price = price;
		this.category = category;
	}

	@Column
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column
	private String brand;

	@Column
	private String color;
	@Column(name = "Item_price")
	private double price;
	@Column
	private String category;
	@OneToOne(mappedBy = "itemDetails")
	@JsonBackReference
	private Item item;

	public ItemDetails() {
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public int getId() {
		return id;
	}

}
