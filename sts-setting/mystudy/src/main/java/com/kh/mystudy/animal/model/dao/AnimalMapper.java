package com.kh.mystudy.animal.model.dao;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

import com.kh.mystudy.animal.model.dto.AnimalDto;

import jakarta.validation.Valid;

@Mapper
public interface AnimalMapper {

	@Insert("INSERT INTO TB_ANIAML VALUES(#{animalNo}, #{animalName}, #{animalAge), 'N')")
	public int insertAnimal(@Valid AnimalDto animal);
	

}
