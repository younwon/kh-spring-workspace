package com.kh.semi.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.FormLoginConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.kh.semi.configuration.filter.JwtFilter;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {
	
	private final JwtFilter jwtFilter;
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) {
		
		// http.formLogin().disable().and().csrf().disable().and().build(); 옛날방식
		/*
		return http.formLogin(
				new Customizer<FormLoginConfigurer<HttpSecurity>>() {
					@Override
					public void customize(FormLoginConfigurer<HttpSecurity> t) {
						t.disable();		
					}
				}).build();
		
		2개방법
		return http.formLogin(t -> t.disable())
				   .formLogin(AbstractHttpConfigurer::disable)
				   .httpBasic(basic -> basic.disable())
				   .httpBasic(AbstractHttpConfigurer::disable)
				   .csrf(c -> c.disable())
				   .csrf(AbstractHttpConfigurer::disable)
				   .build();
				   
		 */
		
		return http
				.formLogin(AbstractHttpConfigurer::disable)
				.httpBasic(AbstractHttpConfigurer::disable)
				.csrf(AbstractHttpConfigurer::disable)
				.authorizeHttpRequests(requests -> {
					requests.requestMatchers(HttpMethod.POST, "/api/members", "/api/auth/login").permitAll();
					requests.requestMatchers("/swagger-ui/**", "/swagger-ui.html", "/v3/api-docs/**").permitAll();
					requests.requestMatchers("/api/admin").hasAuthority("ROLE_ADMIN"); //인증정보를 담는 필터는 AuthorizationFilter 이전에 있어야한다
					requests.requestMatchers("/error").permitAll();
					requests.requestMatchers(HttpMethod.GET, "/api/boards/**", "/uploads/**").permitAll();
					requests.anyRequest().authenticated();
				}).exceptionHandling(e -> e.authenticationEntryPoint(
						new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)
						))
				.sessionManagement(manager -> manager.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
				.build();
		
	}
	
	/*
	 * 1. 토큰 vs 세션
	 * 핵심 : 로그인 상태를 서버가 저장하지 않음
	 * 		
	 * 					세션							토큰
	 * ------------------------------------------------------------------------
	 * 로그인상태		서버 메모리에 보관				클라이언트가 들고 다님
	 * ------------------------------------------------------------------------
	 * 서버증설		스트키 세션, Redis 등			비밀키만 같으면 어느 서버든 검증
	 * ------------------------------------------------------------------------
	 * 서버재시작		기보적으로 로그아웃됨			키만 그대로면 유지
	 * ------------------------------------------------------------------------
	 * 모바일 앱,		쿠키 관리, CORS설정..많음		헤더에 넣으면 끝
	 * React
	 * ------------------------------------------------------------------------
	 * 강제 로그아웃	세션만 비우면 끝				어려움, 만료전까지 유효
	 * ------------------------------------------------------------------------
	 * 탈취			세션을 지워서 바로 차단			만료전까지 못 막음
	 * ------------------------------------------------------------------------
	 * 
	 * 2. Security vs 직접구현
	 * 
	 * 보안코드는 직접 만들수록 빠지는게 많음
	 * 
	 * Security
	 * 검증된 코드 : 비밀번호 비교, 인증 절차 수행
	 * 작성해야하는 코드의 라인 줄어듦 : 조회는 UserDetailsService, 비교는 Encoder 작업 => authenticate()를 호출
	 * 규칙이 한 곳에 모임 : Config클래스만 열어보면됨
	 * 꺼내쓰기 편함 : @AuthenticationPrincipal
	 * 
	 * 단점 : 어려움, 동작흐름을 모르면 403에 갇혀살아야함
	 * --------------------------------------------------------------
	 * 
	 * Security + session 가능 => formLogi사용으로 가능
	 * 
	 * 1. 비밀번호가 맞는지 누가 확인? => 시큐리티
	 * 2. 토큰이 위조됐는지			 => JWT
	 * 3. 관리자만 들어오게 막는거?   => 시큐리티
	 * 
	 * 필터체인의 장점
	 * Controller 가기전에 거른다는 점
	 * 중복제거
	 * 누락방지, 역할 분리
	 * 
	 */
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) {
		return authConfig.getAuthenticationManager();
	}
	
	
	
}
