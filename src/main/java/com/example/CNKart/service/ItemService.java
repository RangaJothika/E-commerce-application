package com.example.CNKart.service;

import com.example.CNKart.entity.Item;
import com.example.CNKart.entity.ItemReview;

public interface ItemService {

	Item getItemById(String id);

	void createItem(Item item);

	void deleteItem(String id);

	void updateItem(Item item);

	

}
