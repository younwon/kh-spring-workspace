package com.kh.tmdb.member.model.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kh.tmdb.exception.DuplicateIdException;
import com.kh.tmdb.member.model.dao.MemberMapper;
import com.kh.tmdb.member.model.dto.RequestMemberDto;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class MemberService {
	
	private final MemberMapper memberMapper;
	private final PasswordEncoder passwordEncoder;

	@Transactional
	public void insertMember(RequestMemberDto member) {
		// 중복된 ID가 있는지 확인
		int count = memberMapper.countByMemberId(member.getMemberId());
		
		if (count > 0) {
			throw new DuplicateIdException("이미 존재하는 아이디 입니다.");
		}
		
		log.info("조회성공");
		
	}

}
