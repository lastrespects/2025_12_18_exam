package com.example.upset.service;

import org.springframework.stereotype.Service;

import com.example.upset.dao.MemberDao;

@Service
public class MemberService {

	MemberDao memberDao;
	public MemberService(MemberDao memberDao) {
		this.memberDao = memberDao;
	}
}
