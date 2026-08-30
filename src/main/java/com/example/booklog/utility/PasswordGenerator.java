package com.example.booklog.utility;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

//ハッシュ化した文字列を返すクラス

public class PasswordGenerator {
	public static void main(String[] arg) {
		//「BCrypt」のインスタンス化
		BCryptPasswordEncoder encoder=new BCryptPasswordEncoder();
		//入力値
		String rawPassword ="12345";
		//パスワードをハッシュ化
		String encodedPassword = encoder.encode(rawPassword);
		//表示
		System.out.println("ハッシュ化されたパスワード:"+ encodedPassword);
	}

}
