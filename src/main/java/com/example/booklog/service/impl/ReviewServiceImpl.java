package com.example.booklog.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.booklog.entity.Author;
import com.example.booklog.entity.Book;
import com.example.booklog.entity.Genre;
import com.example.booklog.entity.Progress;
import com.example.booklog.entity.Publisher;
import com.example.booklog.entity.Review;
import com.example.booklog.form.SearchForm;
import com.example.booklog.repository.BookMapper;
import com.example.booklog.repository.ReviewMapper;
import com.example.booklog.service.ReviewService;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {
	private final ReviewMapper reviewMapper;
	private final BookMapper bookMapper;

	//	レビューを新規登録する
	@Override
	public void createReview(Review review) {
		Book book = review.getBook();

		//Authorの登録 
		if (book.getAuthor() != null) {
			Author author = bookMapper.selectByAuthorName(book.getAuthor().getName());
			if (author != null) {
				book.setAuthor(author);
			} else {
				bookMapper.createAuthor(book.getAuthor());
			}
		}

		//Publisherの登録 
		if (book.getPublisher() != null) {
			Publisher publisher = bookMapper.selectByPubName(book.getPublisher().getName());
			if (publisher != null) {
				book.setPublisher(publisher);
			} else {
				bookMapper.createPublisher(book.getPublisher());
			}
		}

		//Bookの登録 
		Book exBook = bookMapper.selectByBook(book);
		if (exBook != null) {
			review.setBook(exBook);
		} else {
			bookMapper.createBook(book);
		}

		//Genreの登録 
		if (review.getGenre() != null) {
			Genre genre = bookMapper.selectByGenreId(review.getGenre().getId());
			if (genre != null) {
				review.setGenre(genre);
			} else {
				bookMapper.createGenre(review.getGenre());
			}
		}

		//Progressの登録 
		if (review.getProgress() != null) {
			Progress progress = bookMapper.selectByProgId(review.getProgress().getId());
			if (progress != null) {
				review.setProgress(progress);
			} else {
				bookMapper.createProgress(review.getProgress());
			}
		}

		reviewMapper.createReview(review);
	}

	//	レビューを更新する
	@Override
	public void updateReview(Review review) {
		reviewMapper.updateReview(review);
	}

	//	レビューを削除する
	@Override
	public void deleteReview(Integer id) {
		reviewMapper.deleteReview(id);
	}

	//	ジャンル名一覧の取得(入力用)
	@Override
	public List<Genre> findGenres() {
		return reviewMapper.selectGenre();
	}

	//	進捗一名覧の取得(入力用)
	@Override
	public List<Progress> findProgresses() {
		return reviewMapper.selectProgress();
	}

	//	指定されたIDに対応する感想を取得する
	@Override
	public Review findById(Integer id) {
		return reviewMapper.selectById(id);
	}

	//	感想一覧を取得する
	@Override
	public List<Review> findAll() {
		return reviewMapper.selectAll();
	}

	//指定されたユーザーIDに対応する感想一覧を取得する
	@Override
	public List<Review> findByUserId(Integer userId) {
		return reviewMapper.selectByUserId(userId);
	}

	//検索フォームの入力内容に対応する感想一覧を取得する
	@Override
	public List<Review> findResults(SearchForm search) {
		return reviewMapper.selectResults(search);
	}
}
