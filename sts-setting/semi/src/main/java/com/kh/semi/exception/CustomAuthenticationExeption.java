package com.kh.semi.exception;

public class CustomAuthenticationExeption extends RuntimeException{
	public CustomAuthenticationExeption(String msg) {
		super(msg);
	}
	
	public CustomAuthenticationExeption(String msg, Throwable throwable) {
		super(msg);
	}
}
