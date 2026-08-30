package com.example.booklog.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReviewDto {
		private Integer id;
		private String bookTitle;
		private String bookAuthor;
		private String bookPublisher;
		private String userName;
		private String progressName;
		private String genreName;
		private Integer pages;
		private Integer price;
		private LocalDate purchaseDate;
		private LocalDate recordingDate;
		private String Content;
	}
