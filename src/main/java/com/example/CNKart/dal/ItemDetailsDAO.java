package com.example.CNKart.dal;

import org.hibernate.Session;

public interface ItemDetailsDAO {

	void deleteById(String id);

	Session getSession();
}
