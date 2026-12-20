package com.kh.study.review.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kh.study.review.model.service.ReviewService;
import com.kh.study.review.model.vo.ReviewRequest;
import com.kh.study.review.model.vo.ReviewResponse;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequestMapping("/foods/{ucSeq}/reviews")
@CrossOrigin("*")
@RestController
@RequiredArgsConstructor
public class ReviewController {
	private final ReviewService reviewService;
	
	@PostMapping
	public ResponseEntity<Void> insertReview(@Valid @RequestBody ReviewRequest rr
											 ,@PathVariable("ucSeq") @Min(1) Long ucSeq){
		//log.info("{}", rr);
		reviewService.insertReview(ucSeq, rr);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(null);
	}
	
	@GetMapping
	public List<ReviewResponse> selectReviewList(@PathVariable("ucSeq") Long ucSeq){
		return reviewService.selectReviewList(ucSeq);
	}
	
	// 하나의 객체를 가지고 화면에서 받는 일, DB에 넣는 일, 화면에 주는 일을 했었음 하지만 받는 모양과 저장하는 모양을 Review부터는 나눈다
	// JSON(화면) -> ReviewRequest(받는 모양) -> Review(저장하는 모양) -> TB_REVIEW(저장) -> ReviewResponse(보여주는 모양) -> JSON
}
