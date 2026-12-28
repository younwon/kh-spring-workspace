package com.kh.semi.board.model.service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.kh.semi.auth.model.vo.CustomUserDetails;
import com.kh.semi.board.model.dao.BoardMapper;
import com.kh.semi.board.model.dto.BoardRequestDto;
import com.kh.semi.board.model.dto.BoardResponseDto;
import com.kh.semi.board.model.vo.Board;
import com.kh.semi.board.model.vo.BoardSummary;
import com.kh.semi.exception.CustomAuthenticationExeption;
import com.kh.semi.file.FileService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class BoardService {
	
	private final BoardMapper boardMapper;
	private final FileService fileService;

	public void save(BoardRequestDto brd, MultipartFile file, CustomUserDetails user) {
		// Board board = Board.of(brd, user.getUsername(), storeIfPresent(file));
		
		boardMapper.save(Board.of(brd, user.getUsername(), storeIfPresent(file)));
		// 서비스에서 조립코드를 빼버렸기 때문에 무엇을 하는지만 보임
		// 제목 앞뒤 공백을 제거한 것 처럼 글 만들때 규칙을 한곳에 모을 수 있음
	}
	
	private String storeIfPresent(MultipartFile file) {
		return file != null ? fileService.store(file) : null;
	}

	public List<BoardSummary> findAll(int page) {
		//List<BoardSummary> boards = boardMapper.findAll(page * 5, 5);
		//log.info("{}", board);
		/*
		 * 따로 만들어야 하는 때 : 조회한 값과 내보낼 값이 다를 때
		 * => 규칙이라서 DTO를 만드는게 아님 => 모양이 다르니까 만드는것
		 * 
		 * 나가면 안 되는 값이 있음 / 테이블을 그대로 스캔 / 여러 조회 결과를 합침 / 값을 더하거나 바꾸어야함(앞단에서 해결)
		 * 
		 * 이 클래스의 모든 필드를 사용자가 봐도 괜찮으면 그대로 응답
		 */
		return boardMapper.findAll(page * 5, 5);
	}

	public BoardResponseDto findByBoardNo(Long boardNo) {
		
		//Board board = boardMapper.findByBoardNo(boardNo).orElseThrow(() -> new RuntimeException("잘못된 요청입니다"));

		return 	BoardResponseDto.from(boardMapper.findByBoardNo(boardNo)
												 .orElseThrow(() -> new RuntimeException("잘못된 요청입니다")));
	}

	public void updateBoard(@Valid BoardRequestDto brd, Long boardNo, MultipartFile file, CustomUserDetails user) {
		validateUser(boardNo, user.getUsername());
		
		Board updateBoard = Board.of(brd, user.getUsername(), storeIfPresent(file));
		boardMapper.updateBoard(updateBoard, boardNo);
		
	}

	public void deleteByBoardNo(Long boardNo, CustomUserDetails user) {
		validateUser(boardNo, user.getUsername());
		boardMapper.deleteByBoardNo(boardNo);
	}
	
	private void validateUser(Long boardNo, String username) {
		BoardResponseDto board = findByBoardNo(boardNo);
		
		if (!board.getBoardWriter().equals(username)) {
			throw new CustomAuthenticationExeption("잘못된 요청입니다");
		}
	}
	
	/*
	 * BOARD CRUD 끝
	 * 
	 * 돌아가는 코드를 AI가 작성해 줬을 때 이것을 알아보기 위함
	 * 이상한 요청이 와도 버틸 수 있는지, 왜 이렇게 짯는지
	 */
	
	
	
}
