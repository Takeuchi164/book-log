package com.example.booklog.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.booklog.entity.User;
import com.example.booklog.form.LoginForm;
import com.example.booklog.form.UserForm;
import com.example.booklog.helper.UserHelper;
import com.example.booklog.service.UserService;

import lombok.RequiredArgsConstructor;

//ログイン
@Controller
@RequestMapping("/login")
@RequiredArgsConstructor
public class LoginController {

	private final UserService userService;

	//ログイン画面の表示
	@GetMapping
	public String showLogin(@ModelAttribute LoginForm form) {
		//templatesフォルダ配下のlogin.htmlに遷移
		return "login";
	}

	//新規ユーザー登録画面の表示
	@GetMapping("/register")
	public String showRegister(@ModelAttribute UserForm form) {
		//templatesフォルダ配下のlogin.htmlに遷移
		return "register";
	}

	//新規ユーザー登録
	@PostMapping("/register")
	public String register(@Validated UserForm form, BindingResult br,RedirectAttributes attr, Model model) {
		//バリデーションチェック
		if(br.hasErrors()) {
			//入力ページに戻る
			return "register";
		}
		//エンティティへの変換
		User user = UserHelper.convertUser(form);
		//登録実行
		boolean isSuccess=userService.createUser(user);
		if(!isSuccess) {
			model.addAttribute("errorMessage", "このログインIDは既に登録されています: "+user.getLoginId());
			return "register";
		}
		//フラッシュメッセージ
		attr.addFlashAttribute("message", "ユーザー登録が完了しました");
		return "redirect:/login";
	}
}
