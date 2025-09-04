package com.ddu.member.controller;


import org.apache.ibatis.session.SqlSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ddu.member.dao.MemberDao;

import jakarta.servlet.http.HttpServletRequest;


@Controller
public class MemberController {
	
	@Autowired
	private SqlSession sqlSession;
	
	@RequestMapping(value = "/join")
	public String join(HttpServletRequest request, Model model) {
		
		return "join";
	}
	@RequestMapping(value = "/joinOk")
	public String joinOk(HttpServletRequest request, Model model) {
		MemberDao mDao = sqlSession.getMapper(MemberDao.class);
		mDao.joinMemberDao(request.getParameter("id"),request.getParameter("pw"),request.getParameter("name"),request.getParameter("phone"));
		
		return "joinOk";
	}
}
