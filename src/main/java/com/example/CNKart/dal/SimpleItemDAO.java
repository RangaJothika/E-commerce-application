package com.example.CNKart.dal;

import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.CNKart.entity.Item;

import jakarta.persistence.EntityManager;

@Repository
public class SimpleItemDAO implements ItemDAO {

	@Autowired
	EntityManager entityManager;

	@Override
	public Session getSessionObj() {
		return entityManager.unwrap(Session.class);
	}

	@Override
	public Item getItemById(String id) {
		Item item = getSessionObj().get(Item.class, id);
		return item;
	}

	@Override
	public void createItem(Item item) {
		getSessionObj().persist(item);
	}

	@Override
	public void deleteItem(String id) {
		// TODO Auto-generated method stub
		Item item=getItemById(id);
		getSessionObj().delete(item);
	}

	@Override
	public void updateItem(Item item) {
		// TODO Auto-generated method stub
//		get already exisiting obj
		Item currentItem=getItemById(String.valueOf(item.getId()));
//		update it according to the new one
		currentItem.setDescription(item.getDescription());
		currentItem.setName(item.getName());
//		update db with this changed already existign one
		getSessionObj().update(currentItem);
	}

}
