package com.example.booklog.repository;

import org.apache.ibatis.annotations.Mapper;

import com.example.booklog.entity.Author;
import com.example.booklog.entity.Book;
import com.example.booklog.entity.Genre;
import com.example.booklog.entity.Progress;
import com.example.booklog.entity.Publisher;

@Mapper
public interface BookMapper {
	Author selectByAuthorName(String name); //著者名重複チェック用 
	void createAuthor(Author author); //著者名の新規登録 
	
	Publisher selectByPubName(String name); //出版社名重複チェック用
	void createPublisher(Publisher publisher); //出版社名の新規登録 
	
	Genre selectByGenreId(Integer id); //ジャンル名検索
	void createGenre(Genre genre); //ジャンル名の新規登録 
	
	Progress selectByProgId(Integer id); //状態名検索
	void createProgress(Progress progress); //状態名の新規登録 
	
	Book selectByBook(Book book); //本情報の検索 
	void createBook(Book book); //本情報の新規登録 

}
