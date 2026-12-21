package com.kh.semi.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.FormLoginConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
	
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
				.build();
		
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) {
		return authConfig.getAuthenticationManager();
	}
	
	
	
}
