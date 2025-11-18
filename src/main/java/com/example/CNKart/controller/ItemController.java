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

import com.example.CNKart.entity.Item;
import com.example.CNKart.service.ItemService;

@RestController
@RequestMapping("/item")
public class ItemController {
	@Autowired
	ItemService simpleItemService;

	@GetMapping("/{id}")
	public Item getItemById(@PathVariable("id") String id) {
		return simpleItemService.getItemById(id);
	}
//for post we dont need to give id
	@PostMapping("/create")
	public void createItem(@RequestBody Item item) {
		simpleItemService.createItem(item);
	}

	@DeleteMapping("/delete/{id}")
	public void deleteItem(@PathVariable("id") String id) {
		simpleItemService.deleteItem(id);
	}

	//for update we need to give id for hibernate to know which record need to be updated 
	@PutMapping("/update")
	public void updateItem(@RequestBody Item item) {
		simpleItemService.updateItem(item);
	}
}
