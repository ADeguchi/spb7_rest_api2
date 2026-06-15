package com.example.demo.movie;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

//JSONの記述順を決めておく
@JsonPropertyOrder({
	"movieId",
	"movieTitle",
	"screenName",
	"startTime"
})

public class Movie {
	//項目定義
	private Long movieId; //映画ID
	private String movieTitle; //映画タイトル
	private String screenName; //スクリーン名
	private String startTime; //上映開始時刻

	//コンストラクタ
	public Movie() {
	}

	//ゲッターセッター
	public Long getMovieId() {
		return movieId;
	}
	public void setMovieId(Long movieId) {
		this.movieId = movieId;
	}

	public String getMovieTitle() {
		return movieTitle;
	}
	public void setMovieTitle(String movieTitle) {
		this.movieTitle = movieTitle;
	}

	public String getScreenName() {
		return screenName;
	}
	public void setScreenName(String screenName) {
		this.screenName = screenName;
	}

	public String getStartTime() {
		return startTime;
	}
	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}
}