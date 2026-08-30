package com.example.booklog.service;

import java.util.List;

import com.example.booklog.entity.Genre;
import com.example.booklog.entity.Progress;
import com.example.booklog.entity.Review;
import com.example.booklog.form.SearchForm;

public interface ReviewService {
	//	レビューの新規登録
	void createReview(Review review);

	//	レビューの更新
	void updateReview(Review review);
	
	//	レビューの削除
	void deleteReview(Integer id);
	
	//	ジャンル名一覧の取得(入力用)
	List<Genre> findGenres();
	
	//	進捗名一覧の取得(入力用)
	List<Progress> findProgresses();
	
	//	指定されたIDに対応する感想を取得する
	Review findById(Integer id);

	//	感想一覧を取得する
	List<Review> findAll();

	//指定されたユーザーIDに対応する感想一覧を取得する
	List<Review> findByUserId(Integer userId);

	//検索フォームの入力内容に対応する感想一覧を取得する
	List<Review> findResults(SearchForm search);

}
