package com.example.booklog.entity;

import java.time.LocalDate;
import java.util.Collection;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

import lombok.Getter;
@Getter
public class LoginUser extends User{
	
	//追加のフィールド
	private int id;
	private String name;
	private LocalDate birth;
	
	//最低限の情報を保持したUserDetails
	//実装クラスUserを作成する
	public LoginUser(String loginId,String password,Collection<? extends GrantedAuthority> authorities,int id,String name,LocalDate birth) {
		super(loginId,password,authorities);
		this.id=id;
		this.name=name;
		this.birth=birth;
	}
	
}
