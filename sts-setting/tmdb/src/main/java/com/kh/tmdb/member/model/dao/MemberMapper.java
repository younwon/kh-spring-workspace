package com.kh.tmdb.member.model.dao;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface MemberMapper {

	int countByMemberId(String memberId);

}
