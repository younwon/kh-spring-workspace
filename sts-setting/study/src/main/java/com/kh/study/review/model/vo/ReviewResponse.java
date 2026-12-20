package com.kh.study.review.model.vo;

import java.time.format.DateTimeFormatter;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ReviewResponse {
	private Long reivewNo;
	private String reviewContent;
	private String createDate;

	// 도메인 => 응답용으로 옮겨 담기
	
	public static ReviewResponse from(Review review) {
		return new ReviewResponse(review.getReviewNo(),
							  review.getReviewContent(),
							  review.getCreateDate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));	
	}
}
