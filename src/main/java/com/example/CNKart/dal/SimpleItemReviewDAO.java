package com.example.CNKart.dal;

import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.CNKart.entity.ItemReview;

import jakarta.persistence.EntityManager;

@Repository
public class SimpleItemReviewDAO implements ItemReviewDAO {
	@Autowired
	EntityManager entityManager;

	public Session getSession() {
		return entityManager.unwrap(Session.class);
	}

	@Override
//	By matching the object’s data and the entity/table name, Hibernate knows where to insert it.
	public void createReview(ItemReview itemReview) {
		// TODO Auto-generated method stub
		getSession().save(itemReview);
	}

}
