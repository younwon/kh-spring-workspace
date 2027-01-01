package com.kh.tmdb.media.model.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class MediaService {
	
	@Value("${tmdb.api.key}")
	private String token;
	
	//private final ObjectMapper objectMapper;
	
	public String selectMedia(int pageNo) {
		log.info(token);
		HttpRequest request = HttpRequest.newBuilder()
			    .uri(URI.create("https://api.themoviedb.org/3/trending/all/day?language=ko-KR&page="+pageNo))
			    .header("accept", "application/json")//JSON형식으로 응답
			    .header("Authorization", "Bearer "+ token)
			    .method("GET", HttpRequest.BodyPublishers.noBody())
			    .build();
		HttpResponse<String> response = null;
		try {
			response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
			log.info("{}", response.body());
			
			//JsonNode results = objectMapper.readTree(response.body()).get("results");
			
		} catch (IOException | InterruptedException  e) {
			e.printStackTrace();
		}
		
		return response.body();
		
	}

	public String findByMediaId(String mediaType, int tmdbId) {
		
		HttpRequest request = HttpRequest.newBuilder()
			    .uri(URI.create("https://api.themoviedb.org/3/"+ mediaType + "/" + tmdbId + "?language=ko-KR"))
			    .header("accept", "application/json")
			    .header("Authorization", "Bearer " + token)
			    .method("GET", HttpRequest.BodyPublishers.noBody())
			    .build();
			HttpResponse<String> response = null;
			try {
				response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
				System.out.println(response.body());
			} catch (IOException | InterruptedException e) {
				e.printStackTrace();
			}
		
		return response.body();
	}
	
}
