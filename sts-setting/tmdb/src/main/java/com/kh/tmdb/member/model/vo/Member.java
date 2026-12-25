package com.kh.tmdb.member.model.vo;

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
	private String memberEmail;
	private Date createDate;
	private String memberStatus;
	private String role;
	
	public static Member of(String memberId, String hashedPwd, String memberName, String memberEmail) {
		return Member.builder()
					 .memberId(memberId)
					 .memberPwd(hashedPwd)
					 .memberName(memberName)
					 .memberEmail(memberEmail)
					 .role("ROLE_USER")
					 .build();
	}
	

}
