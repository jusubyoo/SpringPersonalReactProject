package com.sist.web.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.sist.web.dto.MemberDTO;
import com.sist.web.service.MemberService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class MemberRestController {
	private final MemberService mService;
	
	@GetMapping("/member/login/{id}/{pwd}")
	public ResponseEntity<MemberDTO> member_login(@PathVariable("id") String id, @PathVariable("pwd") String pwd)
	{
		MemberDTO dto=new MemberDTO();
		try
		{
			dto=mService.memberLogin(id, pwd);
		}catch(Exception ex)
		{
			ex.printStackTrace();
			return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<>(dto,HttpStatus.OK);
	}
}
