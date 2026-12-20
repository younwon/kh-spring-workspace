package com.kh.study.review.model.vo;

import java.time.LocalDateTime;

import com.kh.study.exception.NegativeSeqException;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Review { // 자신이 가진 값으로만 답할 수 있나를 기준으로 로직을 Service에서 할지 DTO에서 할지 정한다
	private Long reviewNo;
	private Long ucSeq;
	private String reviewContent;
	private LocalDateTime createDate;
	
	public static Review create(Long ucSeq, String reviewContent) {
		if (ucSeq == null || ucSeq < 0) {
			throw new NegativeSeqException("맛집 번호가 올바르지 않습니다");
		}
		
		return Review.builder().ucSeq(ucSeq).reviewContent(reviewContent).build();
	}
}
