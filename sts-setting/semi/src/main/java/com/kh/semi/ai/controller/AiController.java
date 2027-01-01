package com.kh.semi.ai.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RequestMapping("/api/chat")
@RestController
@RequiredArgsConstructor
public class AiController {
	private final ChatClient chatClient;
	
	/*
	public AiController(ChatClient.Builder builder) {
		this.chatClient = builder.build();
	}
	
	@GetMapping
	public String chat(@RequestParam(name="query") String query) {
		return chatClient.prompt().system("너는 이제부터 자바 개발자야")
						 .user(query).call().content();
	}
	*/
	@GetMapping
	public String chat(@RequestParam(name="query")String query) {
		return chatClient.prompt().user(query).call().content();
	}
}
