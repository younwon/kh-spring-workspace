package com.kh.tmdb.auth.model.service;

import java.util.Map;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.kh.tmdb.auth.model.dto.LoginRequestDto;
import com.kh.tmdb.auth.model.dto.LoginResponseDto;
import com.kh.tmdb.auth.model.vo.CustomUserDetails;
import com.kh.tmdb.exception.CustomAuthenticationException;
import com.kh.tmdb.token.model.service.TokenService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {
	
	private final AuthenticationManager authenticationManager;
	private final TokenService tokenService;
	
	public LoginResponseDto login(LoginRequestDto loginRequest) {
		
		Authentication auth = null;
		
		log.info("아이디 : {}, 비번 : {}", loginRequest.getMemberId(), loginRequest.getMemberPwd());
		
		try {
			auth = authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(loginRequest.getMemberId(), loginRequest.getMemberPwd())
					);			
		} catch (AuthenticationException e) {
			throw new CustomAuthenticationException("아이디 또는 비밀번호가 일치하지 않습니다.");
		}
		
		CustomUserDetails user = (CustomUserDetails)auth.getPrincipal();
		Map<String, String> tokens = tokenService.getTokens(user);
		log.info("토큰 {}, {}", tokens.get("accessToken"), tokens.get("refreshToken"));
		
		return LoginResponseDto.of(user, tokens);
		
		
	}
	
}
