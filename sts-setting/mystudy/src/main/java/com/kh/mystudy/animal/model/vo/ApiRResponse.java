package com.kh.mystudy.animal.model.vo;

import lombok.Value;

@Value
public class ApiRResponse<T> {
	private final Integer code;
	private final String message;
	private final T data;
}
