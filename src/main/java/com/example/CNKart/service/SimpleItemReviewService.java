package com.example.CNKart.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.CNKart.dal.ItemReviewDAO;
import com.example.CNKart.entity.ItemReview;

import jakarta.transaction.Transactional;
@Service
public class SimpleItemReviewService implements ItemReviewService {
@Autowired
ItemReviewDAO itemReviewDAO;
	@Override
	@Transactional
	public void createReview(ItemReview itemReview) {
		// TODO Auto-generated method stub
		itemReviewDAO.createReview(itemReview);
	}

}
