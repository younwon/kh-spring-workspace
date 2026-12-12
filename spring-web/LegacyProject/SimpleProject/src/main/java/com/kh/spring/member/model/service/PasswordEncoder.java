package com.kh.spring.member.model.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class PasswordEncoder {

	private final BCryptPasswordEncoder passowrEncoder;
	
	public String encode(String rewPassword) {
		return passowrEncoder.encode(rewPassword);
	}
	
	public boolean matches(String rawPassword, String encodedPassword) {
		return passowrEncoder.matches(rawPassword, encodedPassword);
	}
}
