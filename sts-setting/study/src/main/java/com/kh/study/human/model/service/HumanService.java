package com.kh.study.human.model.service;

import org.springframework.stereotype.Service;

import com.kh.study.exception.HumanNameFormatException;
import com.kh.study.human.model.dao.HumanMapper;
import com.kh.study.human.model.dto.HumanDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HumanService {
	private final HumanMapper humanMapper;

	public void insertHuman(HumanDto human) {
		/*
		if (human.getHumanName().trim().length() == 0) {
			throw new HumanNameFormatException("유효하지 않은 이름입니다");
		}
		*/
	}
}
