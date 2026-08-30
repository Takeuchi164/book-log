package com.example.booklog.entity;

import java.time.LocalDate;

import lombok.Data;

@Data
public class Review {
	private Integer id;
	private User user;
	private String content;
	private Genre genre;
	private Integer pages;
	private Integer price;
	private LocalDate purchaseDate;
	private LocalDate recordingDate;
	private Progress progress;
	private Book book;
}
