package com.kh.semi.member.model.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kh.semi.exception.DuplicateIdException;
import com.kh.semi.exception.FailInsertMemberException;
import com.kh.semi.member.model.dao.MemberMapper;
import com.kh.semi.member.model.dto.MemberDto;
import com.kh.semi.member.model.vo.Member;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class MemberService {
	
	private final MemberMapper memberMapper;
	private final PasswordEncoder passwordEncoder;
	
	// final로 하는 이유
	// 1. 추적이 쉽다 : 값이 정해지는 곳은 생성자 한 군데
	// 2. 만들다 만 객체가 없음 : final필드는 생성자에서 채워줘야 컴파일이 가능 구동시점에 문제를 파악할 수 있음
	// 3. 다른곳에 넘겨줘도 안전함
	// 4. 동시에 써도 안전함
	
	@Transactional // 이 메소드 안의 SQL문은 전부 성공하거나 전부 취소 => 원자성 보장
	public void insertMember(MemberDto member) {
		int count = memberMapper.countByMemberId(member.getMemberId());
		
		if (count > 0) {
			throw new DuplicateIdException("이미 존재하는 아이디 입니다");
		}
		
		Member m = Member.create(member.getMemberId(), passwordEncoder.encode(member.getMemberPwd()), member.getMemberName());
		
		int result = memberMapper.insertMember(m);
		
		/*
		 * @Transactional 없이 실행 : 예외가 발생해도 DB에 회원이 저장
		 * @Transactional 붙이고 실행 : 예외가 발생했을 때 DB에 회원이 저장 X => Rollback
		 * 
		 * 발동되는 조건
		 * 1. 발생한 예외가 RuntimeException일 때만 롤백됨
		 * 2. try-catch로 감싸면 롤백이 안됨
		 * 3. 같은 클래스 안에서 @Transactional이 붙은 메소드를 부르면 안 먹힘 
		 */
		
		if (result < 1) {
			throw new FailInsertMemberException("Rollback됨");
		}
		
	}
	
	
}
