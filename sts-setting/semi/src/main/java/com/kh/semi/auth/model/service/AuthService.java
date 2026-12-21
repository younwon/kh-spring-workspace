package com.kh.semi.auth.model.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.kh.semi.auth.model.vo.CustomUserDetails;
import com.kh.semi.member.model.dto.LoginRequestDto;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

	private final AuthenticationManager authenticationManager;
	
	public void login(LoginRequestDto lrd) {
		// 로그인(인증 / Authentication)
		// 1. 유효성 검증(아이디와 비밀번호)
		// 2. 아이디가 DB에 있는 아이디인가?
		// 3. 조회해온 비밀번호 컬럼의 값이 사용자가 입력한 평문으로 만든 값이 맞는가?
		
		Authentication auth = authenticationManager.authenticate(
										   //인테페이스 UserDetailsService를 구현한 클래스를 자동 호출하면서 첫번째 인자값 전달
										   // UserDetails타입을 받아서 두번째 인자로 받은 pw평문과 암호문을 matchs를 알아서 해줌
										   new UsernamePasswordAuthenticationToken(lrd.getMemberId(), lrd.getMemberPwd()) 
										   );
		
		CustomUserDetails user = (CustomUserDetails)auth.getPrincipal();
		log.info("로그인에 성공한 아이디 : {}, 이름 : {}", user.getUsername(), user.getMemberName());
	}

}
