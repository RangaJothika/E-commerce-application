package com.example.CNKart.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.CNKart.entity.Order;
import com.example.CNKart.service.OrderService;

@RestController
@RequestMapping("/order")
public class OrderController {
	@Autowired
	OrderService simpleOrderService;

	@PostMapping("/create")
	public void createOrder(@RequestBody Order order) {
		simpleOrderService.createOrder(order);
	}

	@GetMapping("/{id}")
	public Order getOrderById(@PathVariable("id") String id) {
		return simpleOrderService.getOrderById(id);
	}

	@DeleteMapping("/delete/{id}")
	public void deleteOrder(@PathVariable("id") String id) {
		simpleOrderService.deleteOrder(id);
	}

//for update we need to give id for hibernate to know which record need to be updated 
	@PutMapping("/update")
	public void updateOrder(@RequestBody Order Order) {
		simpleOrderService.updateOrder(Order);
	}
}
