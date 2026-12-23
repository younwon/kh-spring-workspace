package com.kh.semi.member.model.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kh.semi.auth.model.vo.CustomUserDetails;
import com.kh.semi.exception.CustomAuthenticationExeption;
import com.kh.semi.exception.DuplicateIdException;
import com.kh.semi.exception.FailInsertMemberException;
import com.kh.semi.member.model.dao.MemberMapper;
import com.kh.semi.member.model.dto.MemberDto;
import com.kh.semi.member.model.dto.UpdatePasswordDto;
import com.kh.semi.member.model.vo.Member;

import jakarta.validation.Valid;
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

	@Transactional
	public void changePassword(CustomUserDetails user, UpdatePasswordDto upd) {
		// 1. upd => 변경 전 비밀번호, 변경 후 비밀번호, user => DB에서 조회해온 사용장의 정보
		// 2. 비밀번호값에 대한 유효성 검증 => @Valid
		// 3. 현재 요청을 배낸 사용자가 입력한 기존의 비밀번호가 DB에 저장된 비밀번호와 매칭이 잘 되는지 확인
		String memberPwd = upd.getMemberPwd();
		String encodedPwd = user.getPassword();
		
		matchingPassword(memberPwd, encodedPwd);
		
		// 4. 새로운 비밀번호 encoding
		String newPassword = passwordEncoder.encode(upd.getUpdatePwd());
		// 5. Mapper로 PK및 새 비밀번호를 전달 후 UPDATE
		
		memberMapper.changePassword(user.getUsername(), newPassword);
		
		
	}

	public void deleteByPassword(CustomUserDetails user, String password) {
		
		matchingPassword(password, user.getPassword());
		
		memberMapper.deleteByPassword(user.getUsername());
		
	}
	
	private void matchingPassword(String rawPassword, String encodedPassword) {
		if (!passwordEncoder.matches(rawPassword, encodedPassword)) {
			throw new CustomAuthenticationExeption("비밀번호가 일치하지 않습니다");
		}
	}
	
	
}
