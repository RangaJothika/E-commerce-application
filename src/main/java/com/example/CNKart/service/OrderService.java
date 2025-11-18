package com.example.CNKart.service;

import com.example.CNKart.entity.Order;

public interface OrderService {

	void createOrder(Order order);

	Order getOrderById(String id);

	void deleteOrder(String id);

	void updateOrder(Order order);

}
