package com.example.booklog.form;

import java.time.LocalDate;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReviewForm {
	private Integer id;
	
	@NotBlank(message="タイトルを入力してください。")
	private String title;
	
	private String author;
	private String publisher;
	private Integer progressId;
	private Integer genreId;
	@Min(value=0,message = "マイナスの値は入力できません")
	private Integer pages;
	@Min(value=0,message = "マイナスの値は入力できません")	
	private Integer price;
	private LocalDate purchaseDate;
	private String content;
}
