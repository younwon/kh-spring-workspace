package com.kh.tmdb.token.model.service;

import java.beans.Customizer;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.kh.tmdb.auth.model.vo.CustomUserDetails;
import com.kh.tmdb.token.util.TokenUtil;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class TokenService {
	private final TokenUtil tokenUtil;
	
	public Map<String, String> getTokens(CustomUserDetails user) {
		return Map.of("accessToken", tokenUtil.getAccessToken(user),
					  "refreshToken", tokenUtil.getRefreshToken(user));
	}
}
