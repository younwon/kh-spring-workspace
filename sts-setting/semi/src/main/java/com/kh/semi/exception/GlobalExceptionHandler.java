package com.kh.semi.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.kh.semi.exception.model.ErrorResponse;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
	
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
