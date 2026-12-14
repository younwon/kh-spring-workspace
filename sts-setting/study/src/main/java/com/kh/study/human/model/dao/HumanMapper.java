package com.kh.study.human.model.dao;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

import com.kh.study.human.model.dto.HumanDto;

@Mapper
public interface HumanMapper {
	
	@Insert("INSERT INTO TB_HUMAN VALUES(#{humanNo}, #{humanName}, #{humanAge}, 'N')")
	public void save(HumanDto dto);

}
