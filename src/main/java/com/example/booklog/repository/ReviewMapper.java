package com.example.booklog.repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.booklog.entity.Genre;
import com.example.booklog.entity.Progress;
import com.example.booklog.entity.Review;
import com.example.booklog.form.SearchForm;

@Mapper
public interface ReviewMapper {
	void createReview(Review review); //レビューを追加する 
	void updateReview(Review review); //レビューを編集する 
    void deleteReview(@Param("id") Integer id); //レビューを削除する 
    
    List<Genre> selectGenre(); //ジャンル一覧の取得(入力用) 
    List<Progress> selectProgress(); //進捗一覧の取得(入力用) 
	
    Review selectById(@Param("id") Integer id);//指定されたIDに対応する感想を取得する
	List<Review> selectAll();//感想一覧を取得する
	List<Review> selectByUserId(@Param("userId") Integer userId);//指定されたユーザーIDに対応する感想一覧を取得する
	List<Review> selectResults(SearchForm search);//検索フォームの入力内容に対応する感想一覧を取得する

}
