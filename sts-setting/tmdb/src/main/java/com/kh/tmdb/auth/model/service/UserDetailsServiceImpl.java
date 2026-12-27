package com.kh.tmdb.auth.model.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.kh.tmdb.auth.model.dao.AuthMapper;
import com.kh.tmdb.auth.model.vo.CustomUserDetails;
import com.kh.tmdb.member.model.vo.Member;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {
	
	private final AuthMapper authMapper;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		Member user = authMapper.loadUser(username).orElseThrow(() -> new UsernameNotFoundException("존재하지 않는 회원입니다"));
		log.info("조회 결과 : {}", user.getMemberEmail());
		
		return CustomUserDetails.of(user);
	}

}