package com.example.CNKart.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.CNKart.dal.ItemDetailsDAO;

import jakarta.transaction.Transactional;

@Service
public class SimpleItemDetailsService implements ItemDetailsService {
@Autowired
ItemDetailsDAO itemDetailsDAO;
	@Override
	@Transactional
	public void deleteById(String id) {
		// TODO Auto-generated method stub
		itemDetailsDAO.deleteById(id);
	}

}
