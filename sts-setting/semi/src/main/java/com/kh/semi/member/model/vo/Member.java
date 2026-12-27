package com.kh.semi.member.model.vo;

import java.sql.Date;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class Member {
	private Long memberNo;
	private String memberId;
	private String memberPwd;
	private String memberName;
	private String status;
	private Date createDate;
	private String role;
	
	// encode => 넓은 의미로 다른 모양으로 바꾼다
	// 암호화 => encryption => 복호화 가능
	// 해싱 => Hashing(단방향) => 비밀번호
	
	public static Member create(String memberId, String hashedPwd, String memberName) {
		return Member.builder()
					 .memberId(memberId)
					 .memberPwd(hashedPwd)
					 .memberName(memberName)
					 .role("ROLE_USER")
					 .build();
	}
}
