package com.kh.tmdb.exception;

import java.sql.SQLIntegrityConstraintViolationException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.dao.DuplicateKeyException;

import com.kh.tmdb.exception.model.dto.ErrorResponse;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
	
	
	@ExceptionHandler(DuplicateIdException.class)
	public ResponseEntity<ErrorResponse<Void>> handleDuplicateId(DuplicateIdException e){
		return ResponseEntity.badRequest().body(ErrorResponse.of(400, e.getMessage()));
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorResponse<Map<String, String>>> handleMethodArgumentNotValid(MethodArgumentNotValidException e){
		
		//여러 에러 메시지를 하나에 담아서 보내기
		Map<String, String> error = new HashMap<>();
		e.getBindingResult().getFieldErrors().forEach(err -> error.put(err.getField(), err.getDefaultMessage()));
		
		return ResponseEntity.badRequest().body(ErrorResponse.of(400, error));
	}
	
	@ExceptionHandler(InsertFailedException.class)
	public ResponseEntity<ErrorResponse<Void>> handleInsert(InsertFailedException e){
		return ResponseEntity.badRequest().body(ErrorResponse.of(400, e.getMessage()));
	}
	
	@ExceptionHandler(CustomAuthenticationException.class)
	public ResponseEntity<ErrorResponse<Void>> handleCustomAuthentication(CustomAuthenticationException e){
		return ResponseEntity.badRequest().body(ErrorResponse.of(400, e.getMessage()));
	}
	
	
}
