package com.example.booklog.form;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserForm {
	@NotBlank(message="ログインIDを入力してください")
	@Size(min=4,max=10,message="ログインIDは{min}～{max}で入力してください")
	@Pattern(regexp="^[\\x00-\\x7F]*$",message="半角文字のみで入力してください。")
	private String loginId;
	@NotBlank(message="パスワードを入力してください")
	@Size(min=6,max=10,message="パスワードは{min}～{max}で入力してください")
	private String password;
}
