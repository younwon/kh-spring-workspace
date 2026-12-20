package com.kh.mystudy.animal.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AnimalDto {
	@NotNull(message = "회원번호는 필수 작성 요소입니다")
	private Long animalNo;
	@NotBlank(message = "이름은 필수 작성 요소입니다")
	private String animalName;
	@NotNull(message = "나이는 필수 작성 요소입니다")
	@Min(value = 1, message = "나이는 1살 이상이어야합니다")
	private int animalAge;
	private String status;
}
