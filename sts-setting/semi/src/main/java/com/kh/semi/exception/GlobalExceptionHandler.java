package com.kh.semi.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.kh.semi.exception.model.ErrorResponse;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
	
	//@RestControllerAdvice: 여러 컨트롤러에서 발생한 예외를 공통으로 가로채고, 반환값을 JSON/REST 응답
	//@ExceptionHandler(예외클래스.class): 지정한 예외가 발생했을 때 대신 실행될 핸들러 메서드를 만듭니다
	
	@ExceptionHandler(CustomAuthenticationExeption.class)
	public ResponseEntity<ErrorResponse> handleAuthenticationError(CustomAuthenticationExeption e){
		//400인지 401인지 모르게 무조건 401로 응답
		return ResponseEntity.status(401).body(new ErrorResponse(401, e.getMessage(), null));
	}

	@ExceptionHandler(DuplicateIdException.class)
	public ResponseEntity<ErrorResponse> handleDuplicateId(DuplicateIdException e){
		return ResponseEntity.badRequest().body(new ErrorResponse(400, e.getMessage(), null));
	}
	
	@ExceptionHandler(FailInsertMemberException.class)
	public ResponseEntity<ErrorResponse> handleFailInsertMember(FailInsertMemberException e){
		return ResponseEntity.badRequest().body(new ErrorResponse(400, e.getMessage(), null));
	}
}
