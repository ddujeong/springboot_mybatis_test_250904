package com.ddu.member;


import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.ddu.member.dao.MemberDao;
import com.ddu.member.dto.MemberDto;

@SpringBootTest

// @TestPropertySource(locations = "classpath:application-test.properties")
// TEST 용으로 사용할 DB가 설정된 설정 파일을 불러옴 -> 연습 DB 로 테스트를 사용 가능

public class MemberTest {
	
	@Autowired
	private SqlSession sqlSession;
	
	@Test
	@DisplayName("모든 회원 리스트 불러오기 테스트")
	public void memberList() {
		MemberDao mDao = sqlSession.getMapper(MemberDao.class);
		List<MemberDto> mDtos = mDao.memberListDao();
		
		for (MemberDto memberDto : mDtos) {
			System.out.println("회원아이디 : " + memberDto.getMemberid());
			System.out.println("회원비번 : " + memberDto.getMemberpw());
			System.out.println("회원이름 : " + memberDto.getMembername());
			System.out.println("회원전화번호 : " + memberDto.getMemberphone());
			System.out.println("====================");
		}
	}
	@Test
	@DisplayName("회원 삭제테스트")
	public void deleteMember() {
		MemberDao mDao = sqlSession.getMapper(MemberDao.class);
		
		mDao.deleteMember("tiger88");
		memberList();
	}
	
	@Test
	@DisplayName("회원 가입 테스트")
	public void joinMember() {
		MemberDao mDao = sqlSession.getMapper(MemberDao.class);
		mDao.joinMemberDao("kkim", "77777", "김씨", "01045678910");
		memberList();
	}
	
	
	
}
