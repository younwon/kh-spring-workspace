package com.kh.tmdb.auth.model.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.kh.tmdb.auth.model.dto.LoginRequestDto;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {
	
	private final AuthenticationManager authenticationManager; //아이디와 비밀번호가 맞는지 검증함
	
	public void login(@Valid @RequestBody LoginRequestDto loginRequest) {
		
		Authentication auth = null;
		
		log.info("아이디 : {}, 비번 : {}", loginRequest.getMemberId(), loginRequest.getMemberPwd());
		auth = authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(loginRequest.getMemberId(), loginRequest.getMemberPwd())
				);
		
	}
	
	

}
