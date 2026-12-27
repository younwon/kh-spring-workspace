package com.kh.semi.configuration.filter;

import java.io.IOException;
import java.util.Enumeration;

import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.kh.semi.token.util.TokenUtil;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter{
	
	private final TokenUtil tokenUtil;
	private final UserDetailsService userDetailsService;
	
	@Override
	protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
		return request.getRequestURI().equals("/api/auth/login") ||
			   "POST".equals(request.getMethod()) && request.getRequestURI().equals("/api/members");
	}
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		//log.info("필터 지나가유 {} ", request.getRequestURI());
		// 요청 시 헤더에 포함된 필터를 추출해서 필터를 검증하는 작업
		
		
		String authorization = request.getHeader(HttpHeaders.AUTHORIZATION);
		
		if (authorization == null || !authorization.startsWith("Bearer ")) {
			filterChain.doFilter(request, response);
			return;
		}
		
		//log.info("토큰? > {}", authorization);
		
		String token = authorization.substring(7);
		
		// 검증
		try {
			Claims claims = tokenUtil.parseJwt(token);
			String username = claims.getSubject();
			
			UserDetails user = userDetailsService.loadUserByUsername(username);
			
			UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
			authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
			
			SecurityContextHolder.getContext().setAuthentication(authentication);
			
		} catch (ExpiredJwtException e) {
			response.setStatus(401);
			response.setContentType("application/json; charset=UTF-8");
			response.getWriter().write("{\"cod\":401,\"msg\":\"만료된토큰입니다\"}");
			SecurityContextHolder.clearContext();
			
			return;
		} catch (JwtException | UsernameNotFoundException e) {
			response.setStatus(401);
			response.setContentType("application/json; charset=UTF-8");
			response.getWriter().write("{\"code\":401,\"msg\":\"유효하지 않은 토큰입니다\"}");
			SecurityContextHolder.clearContext();
			
			return;
		}
		
		filterChain.doFilter(request, response);
		
	}
}
