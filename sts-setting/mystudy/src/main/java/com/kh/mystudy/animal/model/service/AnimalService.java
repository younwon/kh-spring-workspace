package com.kh.mystudy.animal.model.service;

import org.springframework.stereotype.Service;

import com.kh.mystudy.animal.model.dao.AnimalMapper;
import com.kh.mystudy.animal.model.dto.AnimalDto;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AnimalService {
	private final AnimalMapper animalMapper;

	public int insertAnimal(@Valid AnimalDto animal) {
		int result = animalMapper.insertAnimal(animal);
		
		if (result < 1) {
			//??
		}
		
		return result;
	}

}
