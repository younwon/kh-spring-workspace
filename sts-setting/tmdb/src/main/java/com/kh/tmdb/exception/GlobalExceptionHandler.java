package com.kh.tmdb.exception;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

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
	public ResponseEntity<ErrorResponse<Void>> handleMethodArgumentNotValid(MethodArgumentNotValidException e){
		List<FieldError> err = e.getBindingResult().getFieldErrors();
		for (int i = 0; i < err.size(); i++) {
			log.info("필드명 : {}, 메시지 : {}", err.get(i).getField(), err.get(i).getDefaultMessage());
		}
		
		//여러 에러 메시지를 하나에 담아서 보내려고 이렇게 한거임 밑에 코드 보고 이어서 하면됨
		//Map<String, String> error = new HashMap<>();
		//e.getBindingResult().getFieldErrors().forEach(err -> error.put(err.getField(), err.getDefaultMessage()));
		
		return ResponseEntity.badRequest().body(ErrorResponse.of(400, e.getMessage()));
	}
	
}
