package com.example.booklog.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {
	
	//DI対象が存在すれば、DIして使用する
	private final UserDetailsService userDetailsService;
	private final PasswordEncoder passwordEncoder;
	
	@Autowired
	public CustomAccessDeniedHandler costomAccessDeniedHandler;

	// SecurityFilterChainのBean定義
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
		http
			//★ログイン中の設定
			.authorizeHttpRequests(auth -> auth
			//ログイン中はユーザー登録ページにアクセス不可
			.requestMatchers("/login/**").anonymous())
			//★HTTPリクエストに対するセキュリティ設定
			// カスタム AccessDeniedHandler を設定
			.exceptionHandling(exception -> exception
			.accessDeniedHandler(costomAccessDeniedHandler))
			.authorizeHttpRequests(authz -> authz
			//loginへのアクセス認証は必要としない
			.requestMatchers("/css/**","/img/**","/images/**").permitAll()
			.requestMatchers("/").permitAll()
			.requestMatchers("/login").permitAll()
			.requestMatchers("/login/register").permitAll()
			.requestMatchers("/reviews").permitAll()
			.requestMatchers("/reviews/post").authenticated()
			.requestMatchers("/reviews/mypage").authenticated()
			.requestMatchers("/reviews/{id}").permitAll()
			.requestMatchers("/reviews/search").permitAll()
			.requestMatchers("/reviews/search/results").permitAll()
			.requestMatchers("/error").permitAll()
			//その他のリクエストは認証が必要
			.anyRequest().authenticated())
			//★フォームスペースのログイン設定
			.formLogin(form -> form
			//カスタムログインページのURLを指定
			.loginPage("/login")
			//ログイン処理のURLを指定
			.loginProcessingUrl("/authentication")
			//ユーザー名のname属性を指定
			.usernameParameter("loginIdInput")
			//パスワードのname属性を指定
			.passwordParameter("passwordInput")
			//ログイン成功時のリダイレクト先を指定
			.defaultSuccessUrl("/reviews", true)
			//ログイン失敗時のリダイレクト先を指定
			.failureUrl("/login?error"))
//			//★ログアウト設定
			.logout(logout -> logout
//			//ログアウトを処理するURLを指定
			.logoutUrl("/logout")
//			//ログアウト成功時のリダイレクト先を指定
			.logoutSuccessUrl("/login?logout")
			//ログアウト時にセッションを無効にする
			.invalidateHttpSession(true)
			.deleteCookies("JSESSIONID")
			);
		return http.build();
	}
}
