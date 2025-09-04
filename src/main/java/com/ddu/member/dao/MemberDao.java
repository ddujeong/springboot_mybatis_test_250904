package com.ddu.member.dao;

import java.util.List;

import com.ddu.member.dto.MemberDto;

public interface MemberDao {
	
	public void joinMemberDao(String memberid, String memberpw, String membername, String memberphone);
	
	public List<MemberDto> memberListDao();

	public void deleteMember(String memberid);
}
