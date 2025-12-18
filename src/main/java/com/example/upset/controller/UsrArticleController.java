package com.example.upset.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.upset.service.ArticleService;






@Controller
public class UsrArticleController {

	ArticleService articleService;
	public UsrArticleController(ArticleService articleService) {
		this.articleService= articleService;
	}		
	
	@GetMapping("/usr/article/write")
	public String doWrite(String title,String content) {
		return "/usr/article/write";
	}
	
	@GetMapping("/usr/article/modify")
	public String doModify() {
		return "/usr/article/modify";
	}
	
	
	
	
	
	
}
