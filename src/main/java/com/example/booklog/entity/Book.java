package com.example.booklog.entity;

import lombok.Data;

@Data
public class Book {
	private int id;
	private String title;
	private Author author;
	private Publisher publisher;
}
