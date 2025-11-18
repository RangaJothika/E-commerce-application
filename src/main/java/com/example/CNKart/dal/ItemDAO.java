package com.example.CNKart.dal;

import org.hibernate.Session;

import com.example.CNKart.entity.Item;

public interface ItemDAO {
	public Item getItemById(String id);

	public void createItem(Item item);
	
	public Session getSessionObj();

	public void deleteItem(String id);

	public void updateItem(Item item);
	
}
