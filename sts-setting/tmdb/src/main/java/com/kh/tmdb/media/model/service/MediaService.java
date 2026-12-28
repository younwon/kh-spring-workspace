package com.kh.tmdb.media.model.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class MediaService {
	
	@Value("${tmdb.api.key}")
	private String token;
	
	public String selectMedia(int pageNo) {
		log.info(token);
		HttpRequest request = HttpRequest.newBuilder()
			    .uri(URI.create("https://api.themoviedb.org/3/trending/all/day?language=ko-KR&page="+pageNo))
			    .header("accept", "application/json")
			    .header("Authorization", "Bearer "+ token)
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
