package com.kh.study.human.model.dto;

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
@JsonInclude(JsonInclude.Include.NON_NULL) //null이 아닌 얘들만 조회
public class HumanDto {
	/*
	 * @Size(min=, max) 문자열 길이 체크 / 컬렉션 크기 범위
	 * @Pattern(regexp=) 정규표현식
	 * @Email 이메일 형식 체크
	 * @Positive 양수체크
	 * @Negative 음수체크
	 * @NotNull => null값 불가능 / "" 가능 / "    " 가능   => 모든 타입에 사용이 가능
	 * @NotEmpty => null값 불가능 / "" 가능 / "    " 불가능 => String, Collection, Map, Array
	 * @NotBlank => null값 불가능 / "" 불가능 / "   " 불가능 => String 전용
	 */
	@NotNull(message = "회원번호는 빌수 작성 요소입니다.")
	private Long humanNo;
	@NotBlank(message = "이름은 필수 작성 요소입니다.")
	private String humanName;
	@NotNull(message = "나이는 필수 작성 요소입니다.")
	@Min(value = 1, message = "나이는 1살 이상이어야합니다.")
	private int humanAge;
	private String status;
}
