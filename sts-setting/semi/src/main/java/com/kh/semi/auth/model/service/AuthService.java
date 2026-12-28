package com.kh.semi.auth.model.service;

import java.util.Map;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;

import com.kh.semi.auth.model.dto.LoginResponseDto;
import com.kh.semi.auth.model.vo.CustomUserDetails;
import com.kh.semi.exception.CustomAuthenticationExeption;
import com.kh.semi.auth.model.dto.LoginRequestDto;
import com.kh.semi.token.model.service.TokenService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

	private final AuthenticationManager authenticationManager;
	private final TokenService tokenService;
	
	public LoginResponseDto login(LoginRequestDto lrd) {
		// 로그인(인증 / Authentication)
		// 1. 유효성 검증(아이디와 비밀번호)
		// 2. 아이디가 DB에 있는 아이디인가?
		// 3. 조회해온 비밀번호 컬럼의 값이 사용자가 입력한 평문으로 만든 값이 맞는가?
		
		
		Authentication auth = null; 
		
		
		try {
			auth = authenticationManager.authenticate(
					// 미인증 토큰 생성 -> DaoAuthenticationProvider가 UserDetailsService.loadUserByUsername(memberId) 호출
					// -> 조회된 UserDetails의 암호문과 memberPwd 평문을 PasswordEncoder.matches()로 검증
					new UsernamePasswordAuthenticationToken(lrd.getMemberId(), lrd.getMemberPwd()) 
					);			
		} catch (AuthenticationException e) {
		    log.error("로그인 인증 처리 실패", e);
		    throw new CustomAuthenticationExeption(
		        "아이디 또는 비밀번호가 일치하지 않습니다", e
		    );
		}
		
		CustomUserDetails user = (CustomUserDetails)auth.getPrincipal();
		log.info("로그인에 성공한 아이디 : {}, 이름 : {}", user.getUsername(), user.getMemberName());
		
		Map<String, String> tokens = tokenService.getTokens(user);
		
		/*
		 * 회사마다 다름 서비스마다 다름
		 * 1. 로그인 응답 : AccessToken + 화면에 필요한 최소 정보
		 * 
		 * 2. RefreshToken : 응답 본문 대신 HttpOnly 쿠키로 전달
		 * 
		 * 3. 새로고침 / 앱 시작 : / me
		 */
		
		return LoginResponseDto.builder()
							   .memberId(user.getUsername())
							   .memberName(user.getMemberName())
							   .role(user.getAuthorities().iterator().next().getAuthority())
							   .accessToken(tokens.get("accessToken"))
							   .refreshToken(tokens.get("refreshToken"))
							   .build();
		
	}

}
