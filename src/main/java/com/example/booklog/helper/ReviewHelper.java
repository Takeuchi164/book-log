package com.example.booklog.helper;

import java.util.ArrayList;
import java.util.List;

import com.example.booklog.dto.ReviewDto;
import com.example.booklog.entity.Author;
import com.example.booklog.entity.Book;
import com.example.booklog.entity.Genre;
import com.example.booklog.entity.Progress;
import com.example.booklog.entity.Publisher;
import com.example.booklog.entity.Review;
import com.example.booklog.form.ReviewForm;

public class ReviewHelper {
	//ReviewDtoへの変換
	public static ReviewDto convertReviewDto(Review review) {
		ReviewDto dto = new ReviewDto();
		dto.setId(review.getId());
		dto.setBookTitle(review.getBook().getTitle());
		
		if (review.getBook().getAuthor() != null) {
			dto.setBookAuthor(review.getBook().getAuthor().getName());
		}

		if(review.getBook().getPublisher()!=null) {
			dto.setBookPublisher(review.getBook().getPublisher().getName());
		}
		
		if(review.getUser()!=null) {
			dto.setUserName(review.getUser().getName());
		}
		
		if(review.getProgress()!=null) {
			dto.setProgressName(review.getProgress().getName());
		}
		
		if(review.getGenre()!=null) {
			dto.setGenreName(review.getGenre().getName());
		}
		
		dto.setPages(review.getPages());
		dto.setPrice(review.getPrice());
		dto.setPurchaseDate(review.getPurchaseDate());
		dto.setRecordingDate(review.getRecordingDate());
		dto.setContent(review.getContent());
		return dto;
	}
	
	//ReviewForm->Reviewへの変換 
	public static Review convertReview(ReviewForm form) {
		Review review=new Review();
		review.setId(form.getId());
		
		Book book=new Book();
		review.setBook(book);
		
		book.setTitle(form.getTitle());
		
		Author author=new Author();
		author.setName((form.getAuthor() != null && !form.getAuthor().isBlank()) ?form.getAuthor():"");
		book.setAuthor(author);
		
		Publisher publisher=new Publisher();
		publisher.setName((form.getPublisher() != null && !form.getPublisher().isBlank()) ?form.getPublisher():"");
		book.setPublisher(publisher);
		
		if (form.getGenreId() != null) {
			Genre genre =new Genre();
			genre.setId(form.getGenreId());
			review.setGenre(genre);
		}
		
		if (form.getProgressId() != null) {
			Progress progress=new Progress();
			progress.setId(form.getProgressId());
			review.setProgress(progress);
		}
		
		review.setContent(form.getContent());
		review.setPages(form.getPages());
		review.setPrice(form.getPrice());
		review.setPurchaseDate(form.getPurchaseDate());
		
		return review;
	}
	
	//List<ReviewDto>の変換
	public static List<ReviewDto> convertReviewDtoList(List<Review> reviews){
		List<ReviewDto> reviewDtoList=new ArrayList<>();
		for (Review review : reviews){  
		    ReviewDto dto = convertReviewDto(review);
		    reviewDtoList.add(dto);
		}
		return reviewDtoList;
	}
	
	//Review->ReviewFormの変換 
	public static ReviewForm convertReviewForm(Review review) {
		ReviewForm form=new ReviewForm();
		
		form.setId(review.getId());
		if (review.getBook().getAuthor() != null) {
			form.setAuthor(review.getBook().getAuthor().getName());
		}
		form.setContent(review.getContent());
		if (review.getGenre() != null) {
			form.setGenreId(review.getGenre().getId());
		}
		form.setPages(review.getPages());
		form.setPrice(review.getPrice());
		if (review.getProgress() != null) {
			form.setProgressId(review.getProgress().getId());
		}
		if (review.getBook().getPublisher() != null) {
			form.setPublisher(review.getBook().getPublisher().getName());
		}
		form.setPurchaseDate(review.getPurchaseDate());
		form.setTitle(review.getBook().getTitle());
		
		return form;
	}
	
}
