package com.kh.study.review.model.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.kh.study.exception.NegativeSeqException;
import com.kh.study.review.model.dao.ReviewMapper;
import com.kh.study.review.model.vo.Review;
import com.kh.study.review.model.vo.ReviewRequest;
import com.kh.study.review.model.vo.ReviewResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReviewService {
	private final ReviewMapper reviewMapper;

	public void insertReview(Long ucSeq, @Valid ReviewRequest rr) {
		
		/*
		 * Review 생성의 책입 분리
		//매개변수 어노테이션 @Min과 역할이 다름
		if (ucSeq < 0) {
			throw new NegativeSeqException("맛집번호는 음수일 수 없습니다");
		}
		
		Review r = Review.builder().reviewContent(rr.getReviewContent()).ucSeq(ucSeq).build();
		 */
		
		reviewMapper.insertMapper(Review.create(ucSeq, rr.getReviewContent()));
	}
	
	public List<ReviewResponse> selectReviewList(Long ucSeq){
		List<Review> reviews = reviewMapper.selectReviewList(ucSeq);
		
		/*
		List<ReviewResponse> reviewResponses = new ArrayList<>();
		
		for (int i = 0; i < reviews.size(); i++) {
			Review r = reviews.get(i);
			ReviewResponse response = ReviewResponse.from(r);
			reviewResponses.add(response);
		}
		
		return reviewResponses;
		*/
		
		return reviewMapper.selectReviewList(ucSeq).stream().map(review -> ReviewResponse.from(review)).toList();
		
	}
}
