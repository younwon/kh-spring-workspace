package com.kh.study.api.model.vo;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.ToString;
import lombok.Value;

@Value
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {
	private final Integer code;
	private final String message;
	private final T data;
	
	/*
	 * 제네릭이 오브젝트보다 좋음점
	 * 
	 * 타입 안정성 => Object로 받으면 꺼내 쓸 때 캐스팅을 강제로 해야함, 캐스팅이 틀려도 컴파일러가 못잡음
	 * IDE 자동완성 / 가독성 => ResponseEntity<ApiResponse<Map<String, String>>>
	 */
	
	// static 메소드 패턴
	// 200 성공 응답
	public static <T> ApiResponse<T> success(T data){
		return new ApiResponse<T>(200, "요청에 성공했습니다", data);
	}
	
	public static <T> ApiResponse<T> success() {
		return new ApiResponse<T>(200, "요청에 성공했습니다", null);
	}
	
	//201 성공 응답
	public static <T> ApiResponse<T> created(T date){
		return new ApiResponse<T>(201, "요청에 성공했습니다", date);
	}
	
	//204
	public static <T> ApiResponse<T> noContent() {
		return new ApiResponse<T>(204, "요청에 성공했습니다", null);
	}
	
	// 400
	public static <T> ApiResponse<T> badRequest(T data) {
		return new ApiResponse<T>(400, "유효하지 않은 요청입니다", data);
	}
	
	// 404
	public static <T> ApiResponse<T> notFound() {
		return new ApiResponse<T>(404, "잘못된 요청입니다", null);
	}
	
	// 404
	public static <T> ApiResponse<T> notFound(String msg) {
		return new ApiResponse<T>(404, msg, null);
	}
	
	/*
	 * static Factory pattern
	 * 1. 메소드의 이름으로 역할을 의미할 수 있음 (가동성)
	 * 2. 객체 생성을 한 곳에서 통제 할 수 있음 (유지보수)
	 * 
	 */
}
