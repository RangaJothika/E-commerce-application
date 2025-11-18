package com.example.CNKart.dal;

import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.CNKart.entity.ItemDetails;

import jakarta.persistence.EntityManager;

@Repository
public class SimpleItemDetailsDAO implements ItemDetailsDAO {
	@Autowired
	EntityManager entityManager;
	public Session getSession() {
		return entityManager.unwrap(Session.class);
	}

	@Override
	public void deleteById(String id) {
		// TODO Auto-generated method stub
		Session session=getSession();
		ItemDetails itemDetails=session.get(ItemDetails.class,id);
		session.delete(itemDetails);
	}

}
