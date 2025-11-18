package com.example.CNKart.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.CNKart.dal.ItemDAO;
import com.example.CNKart.entity.Item;
@Service
public class SimpleItemService implements ItemService {
@Autowired
ItemDAO itemDAO;
	@Override
	@Transactional
	public Item getItemById(String id) {
		// TODO Auto-generated method stub
		return itemDAO.getItemById(id);
	}
	@Override
	@Transactional
	public void createItem(Item item) {
		// TODO Auto-generated method stub
		 itemDAO.createItem(item);
	}
	@Override
	@Transactional
	public void deleteItem(String id) {
		// TODO Auto-generated method stub
		itemDAO.deleteItem(id);
	}
	@Override
	@Transactional
	public void updateItem(Item item) {
		// TODO Auto-generated method stub
		itemDAO.updateItem(item);
	}

}
