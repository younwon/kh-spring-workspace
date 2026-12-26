package com.kh.tmdb.exception.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ErrorResponse<T> {
	private int code;
	private String msg;
	private T data;
	
	public static ErrorResponse<Void> of(int code, String msg) {
		return new ErrorResponse<>(code, msg, null);
	}
	
	public static <T> ErrorResponse<T> of(int code, T data){
		return new ErrorResponse<T>(code, null, data);
	}
	
	public static <T> ErrorResponse<T> of(int code, String msg, T data) {
		return new ErrorResponse<>(code, msg, data);
	}
}
