package com.kh.study.human.controller;

import java.util.List;

import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kh.study.api.model.vo.ApiResponse;
import com.kh.study.human.model.dto.HumanDto;
import com.kh.study.human.model.service.HumanService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequestMapping("/humans")
@RestController
@RequiredArgsConstructor
public class HumanController {
	/*
	 * 기술은 불편함 -> 해결 -> 불편함 -> 해결
	 */
	
	
	private final HumanService humanService;
	
	@PostMapping
	public ResponseEntity<?> insertHuman(@Valid HumanDto human){
		
		//log.info("앞단에서 넘어온 사람값 : {}", human);
		
		humanService.insertHuman(human);
		return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.created(null));
	}
	
	@GetMapping
	public ResponseEntity<ApiResponse<List<HumanDto>>> selectHumanList(){
		List<HumanDto> humans = humanService.selectHumanList();
		
		return ResponseEntity.ok(ApiResponse.success(humans));
	}
	
	@GetMapping("/{no}")
	public ResponseEntity<ApiResponse<HumanDto>> selectHuman(@Min(value = 1) @PathVariable("no") Long humanNo){
		HumanDto human = humanService.selectHuman(humanNo);
		return ResponseEntity.ok(ApiResponse.success(human));
	}
	
	
	@PatchMapping("/{no}")
	public ResponseEntity<Void> update(@PathVariable("no") Long humanNo, HumanDto human){
		humanService.update(humanNo, human);
		return ResponseEntity.ok().build();
	}
	
	@DeleteMapping("/{no}")
	public ResponseEntity<Void> delete(@PathVariable("no") Long humanNo){
		humanService.delete(humanNo);
		return ResponseEntity.noContent().build();
		
	}
}
