package com.kh.semi.member.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kh.semi.auth.model.vo.CustomUserDetails;
import com.kh.semi.member.model.dto.MemberDto;
import com.kh.semi.member.model.dto.PasswordDto;
import com.kh.semi.member.model.dto.UpdatePasswordDto;
import com.kh.semi.member.model.service.MemberService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {
	
	// 회원이름바꾸기 구현하기, 로그인, 회원가입, 내정보조회 실행 흐름 그림그리기
	// 포트폴리오 유형 -> 프로그램 만들고 발표 1울 5일 평가 공개
	/*
	 * 기간 : 12/23(수) ~ 1/5(화)
	 * 발표 : 12/24(주제발표), 12/30(중간점검) 1/5(화)
	 * 주제, 기술스택 : 수업시간에 배운 내용안에서는 완전 자유 -> 안배운내용으로는 X
	 * AI 활용 : 가능
	 * 
	 * [ 최소 조건 ]
	 * - 로그인
	 * - 핵심 기능 1개의 CRUD
	 * - 기능 많다고 점수없음 본인이 만든 코드를 얼마나 잘 이해하고 있는가가 중요
	 * 
	 * 참고사항 : 기능이 많다고 추가점수 안줌
	 * [ 발표 ]
	 * 1인당 최대 5분
	 * 시연(영상) + 핵심기능의 흐름 설명 1개만
	 * 
	 * 질의응답 => 채점기준 => 좋은 질문하면 가산점
	 * 공통 질문
	 * 1. 이 기능의 요청이 들어와서 응답이 나갈때까지 설명해보세요
	 * 2. 이 기술을 왜 골랐고 다른 선택지는 없었나요?
	 * 
	 * 추가질문 : 저기 몇행 지우면 어떻게됨? 이 클래스는 왜 2개로 나눔?
	 * 
	 * 질문 -> AI가 해줬어요 혹은 수업시간에 이렇게 했어요는 최악 -> 바로 재평가
	 * 발표 금지어 -> 다들 아시는것처럼, 수업시간에 한대로
	 * 
	 * 주제 정할때 사용자가 해야할 딱 한가지의 행동만 정하고 문장으로 정의 => 나의 서비스는 누가 + 무슨 불편 + 어떻게 해결
	 * 프로세스 생각하기 => 회원가입 -> 로그인 -> 전체보기 -> 인풋요소 검색 -> 상세보기
	 * 딱 필요한거만 고르기 => 인풋요소 검색 -> 상세보기
	 */
	
	private final MemberService memberService;
	
	
	@PostMapping
	public ResponseEntity<Void> insertMember(@Valid @RequestBody MemberDto member){
		memberService.insertMember(member);
		return ResponseEntity.status(201).build();
	}
	
	/*
	 * 로그인 -> 인증(Authentication)
	 * Session 로그인의 조건
	 * 1. 인증된 사용자의 다음 요청은 반드시 그 사용자의 세센이 살아있는 같은 서버 인스턴스로 다시 돌아온다.
	 * 2. 클라이언트는 쿠키를 자동으로 보관하고 자동으로 실어 보낼 능력이 있다
	 * 
	 * 1) 서버가 두 대로 늘어나면 => 스티키 세션(Sticky session)
	 * 1_1) 부하불균형
	 * 1_2) 인스턴스 장애에 대한 직접 노출
	 * 1_3) 무중단 배포도 어려움
	 * 
	 * 2) 브라우저가 아닌 클라이언트
	 * 2_1) 모바일앱(IOS/Android) : URLSession, OkHttp(CookieJar) -> 앱이 종료되거나 다시 설치되면 쿠키 저장소가 초기화)
	 * 2_2) 분리 배포된 SPA(React, Vue) -> origin이 다름(프로토콜, 도메인, 포트가 모두 같음)
	 * 
	 * 원인 : 서버가 클라이언트의 정보를 들고있음
	 * 인증된 사용자의 정보를 서버에서 보관하지말자 => 모든 요청이 자기 스스로를 증명하게 만들자 => 토큰기반인증방식 => JWT
	 * 
	 * JWT가 표준구현
	 * 1. 표준 사양
	 * 2. 언어 중립
	 * 3. 내용이 자체 포함
	 * 4. JSON기반
	 * 문제점
	 * 1. 탈취 => 토큰의 만료시간을 짧게함
	 * 2. 갱신 => 토큰을 두 개 사용
	 * 3. 로그아웃 
	 */
	
	/*
	 * 1. JwtFilter  => 토큰 검증 => 파싱(subject) => DB조회(UserDetailsService) => CustomUserDetails 생성
	 * 2. JwtFilter  => Authentication에 넣어 SecurityContextHolder에 저장
	 * 3. 스프링      => Authentication에서 principal을 뽑으면 CustomUserDetails가 뽑힘
	 */
	@GetMapping("/me")
	public ResponseEntity<?> me(@AuthenticationPrincipal CustomUserDetails user){
		
		//앞에서 JWT필터를 거쳐서 토큰의 사용자 정보를 SecurityContextHolder => Context => Authentication => principal
		//Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		//CustomUserDetails user = (CustomUserDetails)auth.getPrincipal();
		// 어노테이션으로 대체
		
		log.info("user : {}", user);
		
		return ResponseEntity.ok(Map.of("memberId", user.getUsername(),
										"memberName", user.getMemberName(),
										"role", user.getAuthorities().iterator().next().getAuthority()));
	}
	
	//비밀번호 변경
	@PatchMapping
	public ResponseEntity<Void> changePassword(@RequestBody @Valid UpdatePasswordDto upd,
											   @AuthenticationPrincipal CustomUserDetails user){
		
		//log.info("요청 보낸 사용자의 아이디 : {}", user.getUsername());
		
		memberService.changePassword(user, upd);
		return ResponseEntity.ok().build();
	}
	
	@DeleteMapping
	public ResponseEntity<Void> deleteByPassword(@Valid @RequestBody PasswordDto password,
												 @AuthenticationPrincipal CustomUserDetails user){
		
		memberService.deleteByPassword(user, password.getPassword());
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}

}
