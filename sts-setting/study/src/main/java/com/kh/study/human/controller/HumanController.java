package com.kh.study.human.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kh.study.human.model.dto.HumanDto;
import com.kh.study.human.model.service.HumanService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequestMapping("/humans")
@RestController
@RequiredArgsConstructor
public class HumanController {
	private final HumanService humanService;
	
	@PostMapping
	public ResponseEntity<?> insertHuman(@Valid HumanDto human){
		
		//log.info("앞단에서 넘어온 사람값 : {}", human);
		
		humanService.insertHuman(human);
		
		return null;
	}
}
