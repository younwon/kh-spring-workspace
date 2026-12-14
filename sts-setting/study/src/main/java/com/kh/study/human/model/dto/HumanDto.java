package com.kh.study.human.model.dto;

import jakarta.validation.constraints.NotBlank;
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
	
	private Long humanNo;
	@NotBlank(message = "이름은 필수 작성 요소입니다.")
	private String humanName;
	private int humanAge;
	private String status;
}
