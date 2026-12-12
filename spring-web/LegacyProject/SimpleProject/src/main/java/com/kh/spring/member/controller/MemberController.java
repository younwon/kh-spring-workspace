package com.kh.spring.member.controller;

import java.io.UnsupportedEncodingException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.kh.spring.member.model.dto.MemberDto;
import com.kh.spring.member.model.service.MemberService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequiredArgsConstructor
public class MemberController {
	
	/*
	@RequestMapping("login")
	public void login() {
		System.out.println("바로나");
	}
	
	@RequestMapping("login")
	public String login(HttpServletRequest request) {
		
		// 사용자가 입력한 아이디와 비밀번호 겟
		String id = request.getParameter("id");
		String pwd = request.getParameter("pwd");
		
		System.out.printf("id : %s, pwd : %s", id, pwd);
		
		return "main";
	}
	
	@RequestMapping("login")
	public String login(@RequestParam(value = "id") String id, @RequestParam(value = "pwd") String pwd) {
		
		System.out.printf("id : %s, pwd : %s", id, pwd);
		
		return "main";
	}
	
	@RequestMapping("login")
	public String login(String id, String pwd) {
		
		System.out.printf("id : %s, pwd : %s", id, pwd);
		MemberDto md = new MemberDto();
		md.setMemberId(id);
		md.setMemberPwd(pwd);
		
		return "main";
	}
	 */
	
	/*
	 * HandlerAdapter의 판단 방법
	 * 
	 * 1. 매개변수 자리에 기본타입(int, boolean, String, Date...)이 있거나
	 *    @RequestParam 어노테이션이 존재하는 경우 == request.getParameter로 인식 @RequestParam
	 *    
	 * 2. 매개변수 자리에 사용자 정의 클래스(MemberDto, BoardDto, ReplyDto...)이 있거나
	 *    @ModelAttribute 어노테이션이 존재하는 경우 ==  커맨드 객체 방식
	 *    
	 * 커맨드 객체 방식
	 * 
	 * 스프링에서 매개변수 타입의 객체를 기본생성자를 이용해서 생성한 후
	 * 내부적으로 setter메소드를 찾아서 요청 시 전달 값을 해당 필드에 대입해줌
	 * 
	 * 1. 매개변수 자료형에 반드시 기본 생성자가 존재할 것
	 * 2. 전달되는 키 값과 객체의 필드명이 동일할 것
	 * 3. setter 메소드가 반드시 존재할 것
	 */

	@Autowired // 의존성을 주입받는다(비권장하는 방법)(의존성이란 controller가 service에게 의존하게 된다고 해서)
	private final MemberService memberService;
	
	/*
	 * 의존성 주입 장점
	 * - 결합도가 낮아진다 : 구현체를 바꿔도 사용하는 쪽 코드는 그대로(수정할 일이 없음)
	 * - 테스트가 쉬워짐 : 실제 객체 대신 가짜 객체를 넣을 수 있음
	 * - 객체 관리가 통일됨 : 객체 생성 및 생명주기를 스프링이 맡아서 기본적으로 싱그톤으로 하나를 여러곳에서 공유
	 * 
	 * 의존성 주입하는 3가지 방법
	 * 필드 주입, 세터 주입, 생성자주입(권장)
	 */
	
	@RequestMapping("login")
	public String login(MemberDto member, HttpSession session) {
		//System.out.printf("id : %s, pwd : %s", member.getMemberId(), member.getMemberPwd());
		
		// 로그인 구현
		
		MemberDto userInfo = memberService.login(member);
		
		if (userInfo != null) {
			session.setAttribute("loginMember", userInfo);
			
			return "redirect:/";
			
		} else {
			session.setAttribute("msg", "로그인에 실패했습니다");
			return "include/error_page";
		}
		
	}
	
	/*
	@RequestMapping("join")
	public ModelAndView join(ModelAndView mv) {
		mv.setViewName("member/join");
		return mv;
	}
	*/
	
	@GetMapping("join")
	public String join() {
		return "member/join";
	}
	
	@PostMapping("members")
	public String members(MemberDto member, HttpServletRequest request) {
		
		/*
		try {
			request.setCharacterEncoding("UTF-8");
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		*/
		
		//System.out.println(member);
		
		memberService.signUp(member);
		
		return "redirect:/";
		
	}

	@GetMapping("logout")
	public String logout(HttpSession session) {
		session.removeAttribute("loginMember");
		return "redirect:/";
	}
	
	@GetMapping("mypage")
	public String mypage() {
		return "member/mypage";
	}
	/*
	 * 404 : mapping 값을 잘 못 적었구나
	 * 
	 * 405 : mapping 값까진 잘 했는데 GET/POST를 잘 못 적었구나
	 * 
	 * 값 확인 : name속성값 확인, 필드명 확인, 기본생성자 확인(log로 찍어보자)
	 * --------------------------
	 * 프로그래밍 언어 학습 방법 -> 문법공부 -> 문법사용
	 * a,b,c,d,e,f,g...z -> 뭘 만들어야지(x)
	 * 이거 만들어야지 -> c, h, f(o)
	 */
	@PostMapping("edit")
	public String update(MemberDto member, HttpSession session) {
		
		log.info("값 확인하기 : {}, {}", member.getMemberName(), member.getEmail());
		
		// UPDATE TB_MEMBER SET MEMBER_NAME = 입력값, EMAIL = 입력값 WHERE MEMBER_ID = 아이디 AND STATUS = 'N'
		/*
		 * Best Practice
		 * 컨트롤러에서는 세션관리만을 담당
		 * 서비스에서 로직을 구현
		 */
		memberService.update(member, session);
		
		return "redirect:mypage";
	}
	
	@PostMapping("delete")
	public String delete(@RequestParam(value = "memberPwd") String memberPwd, HttpSession session) {
		
		memberService.delete(session, memberPwd);
		
		return "redirect:/";
	}
	
}













