package com.sist.web.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "member")
public class MemberEntity {
	@Id
	private String id;
	
	private String name;
	private String pwd;
}
