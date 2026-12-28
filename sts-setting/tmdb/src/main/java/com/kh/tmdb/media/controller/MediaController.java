package com.kh.tmdb.media.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kh.tmdb.media.model.service.MediaService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/media")
@RequiredArgsConstructor
public class MediaController {
	private final MediaService mediaService;
	
	@GetMapping()
	public ResponseEntity<String> selectMedia(@RequestParam("page") int pageNo){
		log.info("page : {}", pageNo);
		String response = mediaService.selectMedia(pageNo);
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/{mediaType}/{tmdbId}")
	public ResponseEntity<String> findByMediaId(@PathVariable("mediaType") String mediaType, @PathVariable("tmdbId") int tmdbId){
		log.info("타입 : {}, 아이디 : {}", mediaType, tmdbId);
		
		String response = mediaService.findByMediaId(mediaType, tmdbId);
		
		return ResponseEntity.ok(response);
	}

}
