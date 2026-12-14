package com.kh.study.exception;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(HumanNameFormatException.class)
	public ResponseEntity<?> handleBadName(HumanNameFormatException e) {
		Map<String, String> error = Map.of("status", "400", "msg", e.getMessage());
		
		return ResponseEntity.badRequest().body(error);
	}
}
