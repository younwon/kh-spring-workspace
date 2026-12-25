package com.kh.semi.exception.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ErrorResponse {
	private int code;
	private String msg;
	private Object data; // 제네릭으로 하면 컴파일 시점에 검사가능
}
