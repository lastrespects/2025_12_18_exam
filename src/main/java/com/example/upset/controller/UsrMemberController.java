package com.example.upset.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.upset.service.MemberService;





@Controller
public class UsrMemberController {

	MemberService memberService;
	public UsrMemberController(MemberService memberService) {
		this.memberService = memberService;
	}
	
	@GetMapping("/usr/member/login")
	public String dologin(String loginId, String loginPw) {
		return "/usr/member/login";
	}
	
	@GetMapping("/usr/member/join")
	public String dojoin(String loginId, String loginPw, String loginPwChk, String name) {
		return"/usr/member/join";
	}
	
}
