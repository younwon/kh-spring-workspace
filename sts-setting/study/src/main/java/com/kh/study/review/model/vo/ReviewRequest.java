package com.kh.study.review.model.vo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class ReviewRequest {
	
	@NotBlank(message = "리뷰 내용은 필수 작성 요소입니다.")
	@Size(max = 166, message = "리부는 166자까지 작성할 수 있습니다.")
	private String reviewContent;
	/*
	 * reviewNo       -> 시퀀스
	 * usSeq          -> 주소(/food/70/reviews)
	 * reviewContent  -> 사용자
	 * createDate     -> DB(SYSDATE)
	 */
}
