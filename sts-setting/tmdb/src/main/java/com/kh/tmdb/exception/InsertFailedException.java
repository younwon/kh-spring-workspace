package com.kh.tmdb.exception;

public class InsertFailedException extends RuntimeException{
	public InsertFailedException(String msg) {
		super(msg);
	}
}
