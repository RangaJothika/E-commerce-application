package com.example.CNKart.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.CNKart.entity.ItemReview;
import com.example.CNKart.service.ItemReviewService;

@RestController
@RequestMapping("/review")
public class ItemReviewController {
	@Autowired
	ItemReviewService simpleItemService;
	@PostMapping("/create")
	public void createReview(@RequestBody ItemReview itemReview) {
		simpleItemService.createReview (itemReview);
	}
}
