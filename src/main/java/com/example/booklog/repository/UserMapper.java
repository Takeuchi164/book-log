package com.example.booklog.repository;

import org.apache.ibatis.annotations.Mapper;

import com.example.booklog.entity.User;

@Mapper
public interface UserMapper {
	User selectByLoginId(String loginId); //ログインIDで情報を取得します
	void createUser(User user); //新規ユーザーを登録します
}
