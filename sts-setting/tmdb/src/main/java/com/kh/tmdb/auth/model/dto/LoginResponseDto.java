package com.kh.tmdb.auth.model.dto;

import java.util.Map;

import com.kh.tmdb.auth.model.vo.CustomUserDetails;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginResponseDto {
	private String memberId;
	private String memberName;
	private String role;
	private String accessToken;
	private String refreshToken;
	
	public static LoginResponseDto of(CustomUserDetails user, Map<String, String> tokens) {
		return LoginResponseDto.builder()
							   .memberId(user.getUsername())
							   .memberName(user.getMemberName())
							   .role(user.getAuthorities().iterator().next().getAuthority())
							   .accessToken(tokens.get("accessToken"))
							   .refreshToken(tokens.get("refreshToken"))
							   .build();
	}
}
