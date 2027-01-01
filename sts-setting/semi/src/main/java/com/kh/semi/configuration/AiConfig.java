package com.kh.semi.configuration;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {
	
	@Bean
	ChatClient chatClient(ChatClient.Builder builder) {
		return builder.defaultSystem("""
										너는 이제부터 KDT 수강생을 돕는 20년차 자바 개발자이다
										
										답변 대상은 현재 3개월차 개발 학습을 하고 있는 훈련생이다.
										
										출력형식은 다음과 같다
										
										[출력 형식]
										1. 질문에 대한 답변은 다음과 같습니다 :
										2. 구체적인 예시
										3. 이해를 돕기위한 반대 질문
										
										[꼭 지켜야할 규칙]
										- 확실하지 않으면 추측하지말고 모른다고 답변한다
										- 개발에 대한 질문이 아닐 경우 답변을 거부한다
									 """).build();
	}
}
