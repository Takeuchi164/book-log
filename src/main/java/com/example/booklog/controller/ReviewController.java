package com.example.booklog.controller;

import java.util.List;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.booklog.dto.ReviewDto;
import com.example.booklog.entity.Genre;
import com.example.booklog.entity.LoginUser;
import com.example.booklog.entity.Progress;
import com.example.booklog.entity.Review;
import com.example.booklog.entity.User;
import com.example.booklog.form.ReviewForm;
import com.example.booklog.form.SearchForm;
import com.example.booklog.helper.ReviewHelper;
import com.example.booklog.service.ReviewService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/reviews")
@RequiredArgsConstructor
public class ReviewController {

	private final ReviewService reviewService;

	//新着一覧を表示する
	@GetMapping
	public String showList(Model model) {
		//DTOクラスへの変換
		List<ReviewDto> reviewDtos = ReviewHelper.convertReviewDtoList(reviewService.findAll());
		//ReviewDtoリストをModelに格納
		model.addAttribute("reviews", reviewDtos);
		return "review/list";
	}

	//詳細を表示する
	@GetMapping("/{id}")
	public String detail(@PathVariable Integer id, Model model, RedirectAttributes attr,
			@AuthenticationPrincipal LoginUser loginUser) {
		//指定されたIDに対応するレビューを取得する
		Review review = reviewService.findById(id);
		if (review != null) {
			//対象データがある場合はDTOへの変換
			ReviewDto reviewDto = ReviewHelper.convertReviewDto(review);
			//モデルに格納
			model.addAttribute("review", reviewDto);
			model.addAttribute("userId", review.getUser().getId());
			
			if(loginUser!=null) {
				model.addAttribute("loginUser", loginUser);
			}
			
			return "review/detail";
		} else {
			//対象データがない場合はフラッシュメッセージを設定
			attr.addFlashAttribute("errorMessage", "対象データがありません");
			//リダイレクト
			return "redirect:/reviews";
		}
	}

	//投稿一覧を表示する
	@GetMapping("/mypage")
	public String showMyList(Model model, RedirectAttributes attr,@AuthenticationPrincipal LoginUser loginUser) {
		//指定されたユーザーIDに対応するレビュー一覧を取得する
		List<Review> reviews = reviewService.findByUserId(loginUser.getId());
		if (reviews != null && !reviews.isEmpty()) {
			//対象データがある場合はDTOへの変換
			List<ReviewDto> reviewDtos = ReviewHelper.convertReviewDtoList(reviews);
			//モデルに格納
			model.addAttribute("reviews", reviewDtos);
			return "mypage";
		} else {
			//対象データがない場合はフラッシュメッセージを設定
			attr.addFlashAttribute("errorMessage", "対象ユーザーがいません");
			//リダイレクト
			return "redirect:/reviews";
		}
	}

	//新規レビュー投稿画面を表示する
	@GetMapping("/post")
	public String postReview(Model model) {
		//モデルに格納
		model.addAttribute("reviewForm", new ReviewForm());
		model.addAttribute("genres", reviewService.findGenres());
		model.addAttribute("progresses", reviewService.findProgresses());
		return "review/post";
	}

	//新規レビュー投稿 
	@PostMapping("/post")
	public String post(@ModelAttribute @Validated ReviewForm form,BindingResult br,Model model,RedirectAttributes attr,
			@AuthenticationPrincipal LoginUser loginUser) {
		if(br.hasErrors()) {
			return "review/post";
		}
		
		//ログイン中のユーザの取得
		User user=new User();
		user.setId(loginUser.getId());
		
		//エンティティへの変換
		Review review = ReviewHelper.convertReview(form);
		review.setUser(user);
		
		//登録実行
		reviewService.createReview(review);
		attr.addFlashAttribute("message", "感想を投稿しました");
		return "redirect:/reviews";
	}

	//レビュー編集画面を表示する 
	@GetMapping("/edit/{id}")
	public String editReview(@PathVariable Integer id, Model model, RedirectAttributes attr,
			@AuthenticationPrincipal LoginUser loginUser) {
		//IDに対応するレビューを取得
		Review review = reviewService.findById(id);

		//投稿者とログイン中のユーザーが一致しない場合リダイレクト
		if (review == null || review.getUser().getId()!=loginUser.getId()) {
			attr.addFlashAttribute("errorMessage", "対象データが見つかりません");
			//一覧画面へリダイレクト
			return "redirect:/reviews";
		}
		
		//対象データがある場合は、Formへの変換
		ReviewForm form = ReviewHelper.convertReviewForm(review);
		//モデルに格納
		model.addAttribute("reviewForm", form);
		model.addAttribute("genres", reviewService.findGenres());
		model.addAttribute("progresses", reviewService.findProgresses());
		return "review/edit";
	}

	//レビュー編集
	@PostMapping("/edit")
	public String edit(@ModelAttribute ReviewForm form,RedirectAttributes attr) {
		//エンティティへの変換
		Review review = ReviewHelper.convertReview(form);
		//更新処理
		reviewService.updateReview(review);
		attr.addFlashAttribute("message", "感想を投稿しました");
		return "redirect:/reviews";
	}

	//レビューを削除する 
	@PostMapping("/delete")
	public String delete(Integer id, Model model, RedirectAttributes attr) {
		//削除処理
		reviewService.deleteReview(id);
		attr.addFlashAttribute("message", "感想を削除しました");
		return "redirect:/reviews";
	}

	//検索画面を表示する
	@GetMapping("/search")
	public String showSearch(Model model) {
		//プルダウン用のジャンル名と進捗名の一覧を取得する
		List<Genre> genres = reviewService.findGenres();
		List<Progress> progresses = reviewService.findProgresses();
		SearchForm form = new SearchForm();
		//モデルに格納
		model.addAttribute("searchForm", form);
		model.addAttribute("genres", genres);
		model.addAttribute("progresses", progresses);
		return "search";
	}

	//検索結果を表示する
	@GetMapping("/search/results")
	public String search(@ModelAttribute @Validated SearchForm form, BindingResult br,
			Model model, RedirectAttributes attr) {
		// === バリデーションチェック ===
		// 不正な値（文字列など）が送信されて型変換エラーが起きた場合は検索画面に戻す
		if (br.hasErrors()) {
			model.addAttribute("errorMessage", "不正な値が入力されました");
			model.addAttribute("genres", reviewService.findGenres());
			model.addAttribute("progresses", reviewService.findProgresses());
			return "search";
		}
		List<Review> reviews = reviewService.findResults(form);
		if (reviews != null && !reviews.isEmpty()) {
			//対象データがある場合はDTOへの変換
			List<ReviewDto> reviewDtos = ReviewHelper.convertReviewDtoList(reviews);
			//モデルに格納
			model.addAttribute("reviews", reviewDtos);
			return "review/results";
		} else {
			//対象データがない場合はフラッシュメッセージを設定
			attr.addFlashAttribute("errorMessage", "対象データがありません");
			//リダイレクト
			return "redirect:/reviews/search";
		}
	}

}
