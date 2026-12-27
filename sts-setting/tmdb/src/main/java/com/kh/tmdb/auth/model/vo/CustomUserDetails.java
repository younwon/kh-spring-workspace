package com.kh.tmdb.auth.model.vo;

import java.sql.Date;
import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.kh.tmdb.member.model.vo.Member;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class CustomUserDetails implements UserDetails {
	private Long memberNo;
	private String username;
	private String password;
	private String memberName;
	private String memberEmail;
	private Collection<? extends GrantedAuthority> authorities;
	private Date createDate;
	private String memberStatus;
	private String role;
	
	public static CustomUserDetails of(Member user) {
		return CustomUserDetails.builder()
								.memberNo(user.getMemberNo())
								.username(user.getMemberId())
								.password(user.getMemberPwd())
								.memberName(user.getMemberName())
								.memberEmail(user.getMemberEmail())
								.createDate(user.getCreateDate())
								.memberStatus(user.getMemberStatus())
								.role(user.getRole())
								.authorities(List.of(new SimpleGrantedAuthority(user.getRole())))
								.build();
	}
}
