package com.example.booklog.helper;

import com.example.booklog.entity.User;
import com.example.booklog.form.UserForm;

public class UserHelper {
	//FormからUserへの変換
	public static User convertUser(UserForm form) {
		User user=new User();
		user.setLoginId(form.getLoginId());
		user.setPassword(form.getPassword());
		return user;
	}
}
