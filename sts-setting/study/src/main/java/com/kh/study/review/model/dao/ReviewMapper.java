package com.kh.study.review.model.dao;

import java.util.List;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import com.kh.study.review.model.vo.Review;

@Mapper
public interface ReviewMapper {

	@Insert("INSERT INTO TB_REVIEW VALUES(SEQ_REVIEW_NO.NEXTVAL, #{ucSeq}, #{reviewContent}, SYSDATE)")
	void insertMapper(Review review);
	
	@Select("""
			SELECT
				   REVIEW_NO
				 , UC_SEQ
				 , REVIEW_CONTENT
				 , CREATE_DATE
			  FROM
			  	   TB_REVIEW
			 WHERE
			 	   UC_SEQ = #{ucSeq}
			 ORDER
			 	BY
			 	   REVIEW_NO DESC
			""")
	List<Review> selectReviewList(Long ucSeq);

}
