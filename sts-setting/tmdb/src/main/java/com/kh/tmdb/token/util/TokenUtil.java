package com.kh.tmdb.token.util;

import java.time.Duration;
import java.time.Instant;
import java.util.Base64;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.kh.tmdb.auth.model.vo.CustomUserDetails;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class TokenUtil {
	
	@Value("${jwt.secret}")
	private String secretKey;
	private SecretKey key;
	
	@PostConstruct
	public void init() {
		byte[] arr = Base64.getDecoder().decode(secretKey); //Base64로 인코딩된 일반 문자열 바이트 배열로 복원
		this.key = Keys.hmacShaKeyFor(arr); //HMACSHA256 알고리즘에 사용할 자바 SecretKey 객체(길이검사도)
	}
	
	public String getAccessToken(CustomUserDetails user) {
		return createToken(user, Duration.ofMinutes(15));
	}
	
	public String getRefreshToken(CustomUserDetails user) {
		return createToken(user, Duration.ofDays(15));
	}

	private String createToken(CustomUserDetails user, Duration duration) {
		Instant now = Instant.now();
		return Jwts.builder()
				   .subject(user.getUsername()) //식별하는 대표값
				   .issuedAt(Date.from(now)) // 발급시간
				   .expiration(Date.from(now.plus(duration))) //만료시간
				   .claim("memberName", user.getMemberName()) //Payload에 추가할 커스텀 클레임(key-value)
				   .signWith(key) // Signature 만들때 사용할 key
				   .compact(); //토큰(Header.Payload.Signature)을 반환
	}

	public Claims parseJwt(String token) {
		return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
	}
	
	
}
