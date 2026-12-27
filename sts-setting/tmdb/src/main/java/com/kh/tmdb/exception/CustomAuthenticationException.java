package com.kh.tmdb.exception;

public class CustomAuthenticationException extends RuntimeException{
	public CustomAuthenticationException(String msg) {
		super(msg);
	}
}
