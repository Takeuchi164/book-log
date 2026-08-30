package com.example.booklog.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.booklog.entity.LoginUser;
import com.example.booklog.entity.Role;
import com.example.booklog.entity.User;
import com.example.booklog.repository.UserMapper;

import lombok.RequiredArgsConstructor;

//カスタム認証サービス

@Service
@RequiredArgsConstructor
public class LoginUserDatailsServiceImpl implements UserDetailsService {
	//DI 
	private final UserMapper mapper;
	
	@Override
	public UserDetails loadUserByUsername(String loginId)
			throws UsernameNotFoundException{
		//「認証テーブル」からデータを取得
		User user = mapper.selectByLoginId(loginId);
		
		//対象データあれば、UserDetailsの実装クラスを返す
		if (user!=null) {
			//対象データが存在する
			//UserDetailsの実装クラスを返す
			return new LoginUser(user.getLoginId(),
					user.getPassword(),
					getAuthorityList(user.getAuthority()),
					user.getId(),user.getName(),user.getBirth()
					);
		}else {
			//対象データが存在しない
			throw new UsernameNotFoundException(
					loginId + " => 指定しているユーザー名は存在しません");
		}
	}
	
	//権限情報をリストで取得する
	private List<GrantedAuthority> getAuthorityList(Role role){
		//権限リスト
		List<GrantedAuthority> authorities = new ArrayList<>();
		//列挙型からロールを取得
		authorities.add(new SimpleGrantedAuthority(role.name()));
		//ADMINロールの場合、USERの権限も付与
		if(role == Role.ADMIN) {
			authorities.add(
					new SimpleGrantedAuthority(Role.USER.toString()));
		}
		return authorities;
	}
	
}
