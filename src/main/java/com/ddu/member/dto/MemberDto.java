package com.ddu.member.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MemberDto {
	
	private String memberid;
	private String memberpw;
	private String membername;
	private String memberphone;
}
