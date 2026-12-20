package com.kh.study.human.controller;

import java.util.List;

import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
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
@CrossOrigin("*")
@RequestMapping("/humans")
@RestController
@RequiredArgsConstructor
public class HumanController {
	
	private final HumanService humanService;
	
	/*
	 * 파라미터에 사용할 수 있는 에노테이션
	 * 
	 * @RequestParam 쿼리스트링, 폼 값 하나  ?page=1
	 * 
	 * @PathVariable URL경로				/users/1
	 * 
	 * @ModelAttribute 쿼리스트링, 폼 값을 객체로 HTML form 전송
	 * 
	 * @RequestBody	   요청 본문(JSON형태 등)   {"name" : "kim"}
	 * 1. 일반적으로 GET방식에는 사용하지 않음 => 본문을 보내는 POST, PUT, PATCH에서 사용
	 * 2. 메소드당 한 번만 쓸 수 있음 => 본문은 하나만 들어오기 때문
	 * 3. DTO에는 기본생성자가 필요하고, JSON 키 이름이 필드 이름고 같아야 매핑
	 * 4. JSON형식이 깨졌거나 타입이 안맞으면 400이 발생
	 * 5. 요청 헤더에 Content-Type : application/json 이 필요 만약 포함되지 않았다면 415가 발생(axios가 자동으로 붙어줌)
	 */
	
	//200 ok, 201 created, 204 성공 근데 돌려줄건 없어
	
	@PostMapping
	public ResponseEntity<?> insertHuman(@Valid @RequestBody HumanDto human){
		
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
