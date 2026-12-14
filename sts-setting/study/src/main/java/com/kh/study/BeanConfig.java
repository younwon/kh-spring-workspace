package com.kh.study;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration // 하나 이상의 @Bean이 달린 메소드를 포함해서 스프링컨테이너에 빈으로 등록해주는 역할
public class BeanConfig {
	
	// 메소드의 반환값이 스프링컨테이너의 빈으로 등록됨
	@Bean
	public Study study() {
		return new Study();
	}

}
