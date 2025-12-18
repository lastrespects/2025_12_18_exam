package com.example.upset.service;

import org.springframework.stereotype.Service;

import com.example.upset.dao.ArticleDao;

@Service
public class ArticleService {

	ArticleDao articleDao;
	public ArticleService(ArticleDao articleDao) {
		this.articleDao= articleDao;
	}	
}
