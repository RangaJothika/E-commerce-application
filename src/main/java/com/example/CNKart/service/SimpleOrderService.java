package com.example.CNKart.service;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.CNKart.dal.ItemDAO;
import com.example.CNKart.dal.OrderDAO;
import com.example.CNKart.entity.Item;
import com.example.CNKart.entity.Order;
import com.example.CNKart.entity.Order;

@Service
public class SimpleOrderService implements OrderService {
	@Autowired
	OrderDAO simpleOrderDAO;
	@Autowired
	ItemDAO simpleItemDAO;

	@Override
	@Transactional
//	here user will only give item id in req body we only need to fetch their detials and send further as the item 
//	that hte user  order will be already there so no need to give other item details here but item's other
//	details are needed as the obj entity stores a list of item objs not just a list of item ids and if we have 
//	a list of item ids instead it will contradicts the ORM of hibernate which works with managing relationships
//	bw objs not just ids(primitives)

	// it is not strict to do it only in owner or inverse these kind of things can
	// be done in either depending on the business logic and requirements
	public void createOrder(Order order) {
		// TODO Auto-generated method stub
		List<Item> itemsList = new ArrayList<>();
		for (Item item : order.getItems()) {
			String id = String.valueOf(item.getId());
			Item newItem = simpleItemDAO.getItemById(id);// if no such id exists it return null so if we send an item
															// with id tht is not already present in order ,the order
															// will be addedin order table but not in order
															// id(jointable) as one of it is null
			itemsList.add(newItem);
		}
		Order newOrder = new Order();// even it is possible to add the newitem to exisitng order,it si still
										// recommended to create new order only as it
										// will avoid data integrity issues
		newOrder.setItems(itemsList);
		newOrder.setOrderType(order.getOrderType());
		
		simpleOrderDAO.createOrder(newOrder);
	}

	@Transactional
	public Order getOrderById(String id) {
		// TODO Auto-generated method stub
		return simpleOrderDAO.getOrderById(id);
	}

	@Transactional
	public void deleteOrder(String id) {
		// TODO Auto-generated method stub
		simpleOrderDAO.deleteOrder(id);
	}

	@Override
	@Transactional
	public void updateOrder(Order Order) {
		// TODO Auto-generated method stub
		simpleOrderDAO.updateOrder(Order);
	}
}
