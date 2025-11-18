package com.example.CNKart.dal;

import com.example.CNKart.entity.Order;

public interface OrderDAO {

	void createOrder(Order order);

	Order getOrderById(String id);

	String deleteOrder(String id);

	void updateOrder(Order order);


}
