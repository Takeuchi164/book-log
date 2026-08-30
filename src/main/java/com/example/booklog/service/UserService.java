package com.example.booklog.service;

import com.example.booklog.entity.User;

public interface UserService {
	//ユーザー情報を登録
	boolean createUser(User user);
}
