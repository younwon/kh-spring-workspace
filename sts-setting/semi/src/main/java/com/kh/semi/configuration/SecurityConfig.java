package com.kh.semi.configuration;

import java.util.Arrays;
import java.util.List;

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
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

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
				.formLogin(AbstractHttpConfigurer::disable) // SpringScurity가 기본 제공하는 HTML 로그인 폼 페이지와 세션 기반 로그인 처리
				.httpBasic(AbstractHttpConfigurer::disable) // 브라우저 기본 팝업창에 아이디·비밀번호를 Base64로 인코딩해 매 요청마다 보내는 구식 인증 방식
				.csrf(AbstractHttpConfigurer::disable) // 세션과 쿠키를 노리는 요청 위조(CSRF)방어 기능 해제 토큰방식에는 필요하지 않으면 켜두면 POST, PUT, DELETE 요청이 차단됨
				.cors(Customizer.withDefaults())
				//.cors(cors -> cors.configurationSource(corsConfigurationSource()))
				.authorizeHttpRequests(requests -> {
					requests.requestMatchers(HttpMethod.POST, "/api/members", "/api/auth/login").permitAll(); //POST방식의 회원가입 로그인 허용
					requests.requestMatchers("/swagger-ui/**", "/swagger-ui.html", "/v3/api-docs/**").permitAll(); // Swagger화면과 API명세 JSON 허용
					requests.requestMatchers("/api/admin").hasAuthority("ROLE_ADMIN"); //인증정보를 담는 필터는 AuthorizationFilter 이전에 있어야한다
					requests.requestMatchers("/error").permitAll(); // @Vaild 혹은 다른 예외가 터지면 스프링 부트는 기본 에러 응답을 만들기 위해 내부적으로 /error경로로 이동 이때 permitAll()로 열려 있지 않으면, /error로 넘어가는 순간 시큐리티가 막아서 원래 에러 대신 401 Unauthorized로 덮어씌워집니다.
					
					requests.requestMatchers(HttpMethod.GET, "/api/boards/**", "/uploads/**", "/api/comments", "/api/chat").permitAll();
					
					
					requests.anyRequest().authenticated(); // 위 규칙들 제외 모든 요청은 로그인(인증)을 거치도록 막음
				}).exceptionHandling(e -> e.authenticationEntryPoint( //인증 실패 시 응답 방식 지정
						new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED) // 401 승인되지 않음
						))
				.sessionManagement(manager -> manager.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // SpringSecurity가 서버 메모리에 HttpSession을 생성하지 않고 기존 세션을 인증에 쓰지 않도록 지정
				.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class) // 커스텀 JWT필터 위치 지정(기본 로그인 처리 필터가 실해되기 바로 앞단에 끼워 넣는다 덕분에 요청이 들어오면 가장 먼저 jwtFilter가 요청 헤더의 JWT 토큰을 검사하고 유효하면 SecurityContextHolder에 사용자 인증정보와 권한을 담아서 다음 단계로
				.build();
		
		/* SecurityContextHolderFilter (환경 준비) -> HeaderWriterFilter (사전 방어)
		 * ->CorsFilter (사전 방어) -> CsrfFilter (사전 방어) -> LogoutFilter (인증 해제)
		 * -> UsernamePasswordAuthenticationFilter (인증) -> BasicAuthenticationFilter (인증)
		 * -> ExceptionTranslationFilter (예외 변환) -> AuthorizationFilter (최종 인가)
		 */
		
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) {
		return authConfig.getAuthenticationManager();
	}
	
	@Bean
	public CorsConfigurationSource corsConfigurationSource() {
		CorsConfiguration configuration = new CorsConfiguration();
		configuration.setAllowedOrigins(List.of("http://localhost:5173", "http://localhost:5174"));
		configuration.setAllowedMethods(List.of("POST", "GET", "PATCH", "DELETE", "PUT", "OPTIONS")); //OPTIONS는 브라우저가 맨처음 보내는 요청
		configuration.setAllowedHeaders(List.of("Authorization", "Content-Type"));
		configuration.setAllowCredentials(true); // 쿠키관련 설정
		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**", configuration);
		return source;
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
	
	
	
	
}
