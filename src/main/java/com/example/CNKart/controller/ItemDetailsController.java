package com.example.CNKart.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.CNKart.service.ItemDetailsService;

import jakarta.persistence.*;

@RestController
@RequestMapping("/itemDetails")
public class ItemDetailsController {
	@Autowired
	ItemDetailsService itemDetailsService;

	@DeleteMapping("/delete/{id}")
	public void deleteById(@PathVariable String id) {
		itemDetailsService.deleteById(id);
	}
}
