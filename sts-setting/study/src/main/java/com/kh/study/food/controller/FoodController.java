package com.kh.study.food.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kh.study.food.model.service.FoodService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@CrossOrigin("*")
@RequestMapping("foods")
@RequiredArgsConstructor
public class FoodController {
	private final FoodService foodService;
	
	@GetMapping
	public String getFoods(@RequestParam("pageNo") int pageNo) {
		return foodService.getFoods(pageNo);
	}
	
	@GetMapping("/{id}")
	public String getFood(@PathVariable("id") int id) {
		return foodService.getFood(id);
	}
}
