package com.example.booklog.service.impl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.booklog.entity.User;
import com.example.booklog.repository.UserMapper;
import com.example.booklog.service.UserService;

import lombok.RequiredArgsConstructor;

//User:サービス実装クラス
@Service
@Transactional
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

	//DI
	private final UserMapper mapper;
	private final PasswordEncoder encoder;
	
	@Override
	public boolean createUser(User user) {
		if(mapper.selectByLoginId(user.getLoginId())!=null) {
			return false;
		}else {
			//パスワードをハッシュ化
			String encodedPassword = encoder.encode(user.getPassword());
			//userにハッシュ化したパスワードを上書き
			user.setPassword(encodedPassword);
			//データベースに登録。
			mapper.createUser(user);
			return true;
		}
	}
}
