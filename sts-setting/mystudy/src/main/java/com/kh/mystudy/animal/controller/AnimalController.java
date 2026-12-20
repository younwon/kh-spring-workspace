package com.kh.mystudy.animal.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kh.mystudy.animal.model.dto.AnimalDto;
import com.kh.mystudy.animal.model.service.AnimalService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequestMapping("/animal")
@RestController
@RequiredArgsConstructor
public class AnimalController {

	private final AnimalService animalService;
	
	@PostMapping
	public ResponseEntity<Void> insertAnimal(@Valid AnimalDto animal){
		
		int result = animalService.insertAnimal(animal);
		return null;
	}
	
	
	@DeleteMapping("/{no}")
	public ResponseEntity<Void> delete(@PathVariable("no") Long ainmalNo){
		
		return null;
	}
}
