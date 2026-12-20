package com.kh.study;

import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@Tag(name = "부트 공부용 API", description = "API 명세 작성해보기")
@CrossOrigin("*")
@RestController
@RequestMapping("study")
@RequiredArgsConstructor
public class StudyContorller {
	/*
	 * Spring Stater
	 * 특정 기능에 필요한 의존성 라이브러리들을 한 번에 관리할 수 있는 개념
	 * 웹 개발 하려면 -> Servlet, Spring MVC, DispatcherServlet, JSON관련 라이브러리...등 많음
	 * -> Spring Boot Starter Web : 웹 애플리케이션 개발에 필요한 의존성 라이브러리들이 모여있음
	 * 
	 * 개발을 할 때 필요한 기능이 있으면 Starter에서 추가하고 의존성 관리를 직접하지 않음
	 * 모든 개발자가 동일한 Starter를 사용 => 프로젝트 간 의존성 충돌도 방지할 수 있음
	 */
	
	private final Study study;
	
	@Operation(summary = "응답 테스트", description = "키 벨류로 반환")
	@ApiResponses({
		@ApiResponse(responseCode = "200", description = "응답 반환 성공"),
		@ApiResponse(responseCode = "404", description = "존재하지 않는 자원")
	})
	@GetMapping
	public Map<String, String> test() {
		return Map.of("result", "요청성공");
	}
}
