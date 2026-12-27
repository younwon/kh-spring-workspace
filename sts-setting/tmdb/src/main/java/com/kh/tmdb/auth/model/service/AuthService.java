package com.kh.tmdb.auth.model.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.kh.tmdb.auth.model.dto.LoginRequestDto;
import com.kh.tmdb.exception.CustomAuthenticationException;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {
	
	private final AuthenticationManager authenticationManager; //아이디와 비밀번호가 맞는지 검증함
	
	public void login(LoginRequestDto loginRequest) {
		
		Authentication auth = null;
		
		log.info("아이디 : {}, 비번 : {}", loginRequest.getMemberId(), loginRequest.getMemberPwd());
		
		try {
			auth = authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(loginRequest.getMemberId(), loginRequest.getMemberPwd())
					);			
		} catch (AuthenticationException e) {
			throw new CustomAuthenticationException("아이디 또는 비밀번호가 일치하지 않습니다.");
		}
		
		log.info("성공?? : {}", auth.getPrincipal());
		
	}
	
	

}
