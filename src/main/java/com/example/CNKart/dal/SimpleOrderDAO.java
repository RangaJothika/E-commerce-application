package com.example.CNKart.dal;

import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.CNKart.entity.Order;
import com.example.CNKart.entity.Order;

import jakarta.persistence.EntityManager;

@Repository
public class SimpleOrderDAO implements OrderDAO {
	@Autowired
	EntityManager entityManager;

	public Session getSessionObj() {
		return entityManager.unwrap(Session.class);
	}

	@Override
	public void createOrder(Order order) {
		// TODO Auto-generated method stub
		getSessionObj().save(order);
	}

	@Override
	public Order getOrderById(String id) {
		Order Order = getSessionObj().get(Order.class, id);
		return Order;
	}

	@Override
	public String deleteOrder(String id) {
		// TODO Auto-generated method stub
		Order Order = getOrderById(id);
		getSessionObj().delete(Order);
		return "Order has been deleted successfully!!!";
	}

	@Override
	public void updateOrder(Order Order) {
		// TODO Auto-generated method stub
//		get already exisiting obj
		Order currentOrder = getOrderById(String.valueOf(Order.getId()));
//		update it according to the new one
		currentOrder.setOrderType(Order.getOrderType());
		currentOrder.setItems(Order.getItems());
//		update db with this changed already existign one
		getSessionObj().update(currentOrder);
	}
}
