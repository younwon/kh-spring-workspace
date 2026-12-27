package com.kh.tmdb.auth.model.dao;

import java.util.Optional;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import com.kh.tmdb.member.model.vo.Member;

@Mapper
public interface AuthMapper {

	@Select("""
				SELECT
					   MEMBER_NO
				 	 , MEMBER_ID
					 , MEMBER_PWD
					 , MEMBER_NAME
					 , MEMBER_EMAIL
					 , CREATE_DATE
					 , MEMBER_STATUS
					 , ROLE
				  FROM
				  	   TMDB_MEMBER
				 WHERE
				 	   MEMBER_STATUS = 'N'
				   AND
				   	   MEMBER_ID = #{username}
			""")
	Optional<Member> loadUser(String username);

}
