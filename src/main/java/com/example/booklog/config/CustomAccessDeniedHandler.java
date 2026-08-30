package com.example.booklog.config;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

@Component
public class CustomAccessDeniedHandler implements AccessDeniedHandler{

	@Override
	public void handle(HttpServletRequest request, 
            HttpServletResponse response,
            AccessDeniedException accessDeniedException) throws IOException,ServletException{
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		
		//ログイン済みユーザーが「未ログイン専用ページ」等にアクセスして拒否された場合
		if(auth != null && auth.isAuthenticated()) {
			//ダッシュボード等へ自動ダイレクト
			response.sendRedirect(request.getContextPath()+"/reviews");
			return;
		}
	}
}
