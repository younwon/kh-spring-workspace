package com.kh.study.exception;

import com.kh.study.BeanConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.kh.study.api.model.vo.ApiResponse;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

	private final BeanConfig beanConfig;

	GlobalExceptionHandler(BeanConfig beanConfig) {
		this.beanConfig = beanConfig;
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<?> handleValidation(MethodArgumentNotValidException e){
//		List<FieldError> err = e.getBindingResult().getFieldErrors();
//		for (int i = 0; i < err.size(); i++) {
//			log.info("필드명 : {}, 메시지 : {}", err.get(i).getField(), err.get(i).getDefaultMessage());
//		}
		
//		for (int i = 0; i < err.size(); i++) {
//			error.put(err.get(i).getField(), err.get(i).getDefaultMessage());
//		}
		
		Map<String, String> error = new HashMap<>();
		e.getBindingResult().getFieldErrors().forEach(err -> error.put(err.getField(), err.getDefaultMessage()));
		
		ApiResponse ar = new ApiResponse(400, "유효하지 않은 요청입니다", error);
		
		return ResponseEntity.badRequest().body(ar);
	}
	
	@ExceptionHandler(HumanNameFormatException.class)
	public ResponseEntity<?> handleBadName(HumanNameFormatException e) {
		Map<String, String> error = Map.of("status", "400", "msg", e.getMessage());
		
		ApiResponse ar = new ApiResponse(400, "유효하지 않은 요청입니다", null);
		
		return ResponseEntity.badRequest().body(error);
	}
	@ExceptionHandler(NegativeSeqException.class)
	public ResponseEntity<ApiResponse<Void>> handleNegativeSeq(NegativeSeqException e){
		return ResponseEntity.badRequest().body(new ApiResponse<Void>(400, e.getMessage(), null));
	}
	
	@ExceptionHandler(HumanNotFoundException.class)
	public ResponseEntity<ApiResponse<Void>> handleNotFount(HumanNotFoundException e){
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.notFound(e.getMessage()));
	}
	
}
