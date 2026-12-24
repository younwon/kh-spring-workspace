package com.kh.semi.board.model.vo;

import java.time.LocalDateTime;

import com.kh.semi.board.model.dto.BoardRequestDto;

import lombok.Builder;
import lombok.Data;
import lombok.Value;
import lombok.extern.slf4j.Slf4j;

@Slf4j
//@Data //mybatis를 사용하는 환경에서는 VO에 Setter를 넣을 때도 있다(실무에서는 많이 이렇게함)
@Value
@Builder
public class Board {
	private Long boardNo;
	private String boardTitle;
	private String boardWriter;
	private String boardContent;
	private String fileUrl;
	private LocalDateTime createDate;
	private String status;
	
	/*
	 * create : 새로 만든다는걸 강조 
	 * from   : 하나를 받아서 변환해서 만들 때
	 * of     : 여러 값을 모아서 하나로 만들 때
	 */
	
	public static Board of(BoardRequestDto board, String writer, String fileUrl) {
		//log.info("wirter : {}", writer);
		return Board.builder()
					.boardTitle(board.getBoardTitle().trim())
					.boardContent(board.getBoardContent())
					.boardWriter(writer)
					.fileUrl(fileUrl)
					.build();
	}
}
