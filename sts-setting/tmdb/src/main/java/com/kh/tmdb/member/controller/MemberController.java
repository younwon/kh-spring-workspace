package com.kh.tmdb.member.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kh.tmdb.auth.model.vo.CustomUserDetails;
import com.kh.tmdb.member.model.dto.RequestMemberDto;
import com.kh.tmdb.member.model.service.MemberService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {
	
	private final MemberService memberService;
	
	@PostMapping
	public ResponseEntity<Void> insertMember(@Valid @RequestBody RequestMemberDto member){
		log.info("ID : {}, PW : {}, 이름 : {}, 이메일 : {}", member.getMemberId(), member.getMemberPwd(), member.getMemberName(), member.getMemberEmail());
		memberService.insertMember(member);
		return ResponseEntity.status(201).build();
	}
	
	@GetMapping("/me")
	public ResponseEntity<Map<String, String>> me(@AuthenticationPrincipal CustomUserDetails user){
		log.info("user : {}", user);
		
		return ResponseEntity.ok(Map.of("memberId", user.getUsername(),
										"memberName", user.getMemberName(),
										"role", user.getAuthorities().iterator().next().getAuthority()));
	}
}
