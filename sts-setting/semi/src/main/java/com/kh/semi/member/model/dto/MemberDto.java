package com.kh.semi.member.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor // Jackson이 JSON을 객체로 역질렬화할 때 기본 생성자로 빈 객체를 먼저 만듬
@AllArgsConstructor // 테스트 코드 작성 시 객체를 한 줄로 편하게 생성하거나, @Builder와 함께 쓸 때 필요
@Getter
@Setter
@ToString
public class MemberDto {
	@Pattern(regexp = "^[a-zA-Z0-9]*$", message = "아이디는 영어 / 숫자만 가능합니다.")
	@Size(min=5, max=20, message = "아이디는 4글자 이상 20글자 이하만 사용할 수 있습니다.")
	@NotBlank(message = "아이디 값은 필수 입력사항입니다.")
	private String memberId;
	@Pattern(regexp = "^[a-zA-Z0-9]*$", message = "비밀번호는 영어 / 숫자만 가능합니다.")
	@Size(min=8, max=13, message = "비밀번호는 8글자 이상 13글자 이하만 사용할 수 있습니다.")
	@NotBlank(message = "비밀번호 값은 필수 입력사항입니다.")
	private String memberPwd;
	@Size(min=2, max=8, message = "이름은 2글자 이상 8글자 이하만 사용할 수 있습니다.")
	@NotBlank(message = "이름은 비어있을 수 없습니다.")
	private String memberName;
}
