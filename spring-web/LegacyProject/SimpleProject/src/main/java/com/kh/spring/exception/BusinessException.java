package com.kh.spring.exception;

public class BusinessException extends RuntimeException {
	
	public BusinessException(String message) {
		//BusinessException는 개발자가 의도적으로 예외를 발생시킨 예외를 구분하기 위해서
		super(message);
	}
}
