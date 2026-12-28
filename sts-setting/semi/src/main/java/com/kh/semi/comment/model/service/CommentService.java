package com.kh.semi.comment.model.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.kh.semi.auth.model.vo.CustomUserDetails;
import com.kh.semi.board.model.service.BoardService;
import com.kh.semi.comment.model.dao.CommentMapper;
import com.kh.semi.comment.model.dto.CommentRequestDto;
import com.kh.semi.comment.model.dto.CommentResponseDto;
import com.kh.semi.comment.model.vo.Comment;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class CommentService {
	
	private final CommentMapper commentMapper;
	private final BoardService boardService;

	public void save(CommentRequestDto crd, CustomUserDetails user) {
		// 무슨 값이 필요하자? => 작성자, 내용, 게시글 번호
		// 유효성 검사 -> DB에 존재하는 게시글인가
		boardService.findByBoardNo(crd.getRefBoardNo());
		
		// INSERT => VO
		Comment comment = Comment.of(user.getUsername(), crd.getCommentContent(), crd.getRefBoardNo());
		commentMapper.save(comment);
		
	}

	public List<CommentResponseDto> findByRefBoardNo(Long boardNo) {
		
		boardService.findByBoardNo(boardNo);
		List<Comment> c = commentMapper.findByBoardNo(boardNo);
		
		List<CommentResponseDto> comments = new ArrayList<>();
		
		comments = c.stream().map(coment -> CommentResponseDto.from(coment)).toList();
		
		c.stream();
		
		return comments;
	}
	
	/*
	 * 발표는 취소
	 * 
	 * 문서작업으로 대체 + 1대1로 강사에게 설명 및 질의응답
	 * 
	 * 오늘 제출 : 기획 문서(수업 끝나기 전까지)
	 * 
	 * 1. 프로젝트 명
	 * 2. 한 줄 소개 : "누구"의 어떤 "불편함"을 "어떻게" 해결하는 서비스
	 * 
	 * 3. 핵심 기능 한 개 : 진짜로 프로젝트에서 제일 중요한 핵심기능 딱 한개만(로그인)
	 * 4. 나머지 기능 목록 : 꼭 만들고 싶은것 / 시간 남으면 만들 것
	 * 5. 테이블 설계 목록 : 테이블명, 주요컬럼, 연결관계
	 * 6. API 목록 : URL(/api/tables), 메소드, 로그인 필요여부
	 * 7. 날짜별 계획 : 12/28 ~ 1/4(아주 구체적이고 지킬 수 있는 상세한 계획)
	 * 8. 이승철에게 도움을 받아야하는 부분 : ???
	 * 
	 * 성의있게 작성하기(이쁘게 안꾸며도됨 텍스트만 있어도됨) + AI 사용해도됨 => 내용에 대해서 질문할거임
	 * 
	 */
}
