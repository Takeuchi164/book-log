package com.example.booklog.entity;

import java.time.LocalDate;

import lombok.Data;

@Data
public class User {
	private int id;//id
	private String loginId;//ログインID
	private String password;//パスワード
	private String name;//ユーザー名
	private LocalDate birth;//生年月日
	private Role authority;//権限
}
