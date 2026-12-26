package com.kh.tmdb.member.model.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kh.tmdb.exception.DuplicateIdException;
import com.kh.tmdb.exception.InsertFailedException;
import com.kh.tmdb.member.model.dao.MemberMapper;
import com.kh.tmdb.member.model.dto.RequestMemberDto;
import com.kh.tmdb.member.model.vo.Member;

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
	public void insertMember(RequestMemberDto requestMember) {
		// 중복된 ID가 있는지 확인
		log.info("아이디 : {}", requestMember.getMemberId());
		int count = memberMapper.countByMemberId(requestMember.getMemberId());
		log.info("count : {} ", count);
		
		if (count > 0) {
			log.info("조건문으로 들어옴");
			throw new DuplicateIdException("이미 존재하는 아이디 입니다.");
		}
		log.info("조건문 무시하고 넘어옴");
		
		Member member = Member.of(requestMember.getMemberId(), passwordEncoder.encode(requestMember.getMemberPwd()), 
								  requestMember.getMemberName(), requestMember.getMemberEmail());
		
		log.info("pw : {}", member.getMemberPwd());
		
		int result = memberMapper.insertMember(member);
		
		if (result < 1) {
			throw new InsertFailedException("회원가입에 실패했습니다.");
		}
		
	}

}
