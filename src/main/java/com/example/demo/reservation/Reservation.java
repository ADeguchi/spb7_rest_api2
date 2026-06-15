package com.example.demo.reservation;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

//JSONの記述順を決めておく
@JsonPropertyOrder({
	"reservationId",
	"movieId",
	"movieTitle",
	"seatId",
	"rowName",
	"seatNumber",
	"customerName",
	"reservedAt"
})

public class Reservation {
	//項目定義
	private Long reservationId; //予約ID

	@NotNull
	private Long movieId; //映画ID

	private String movieTitle; //映画タイトル

	@NotNull
	private Long seatId; //座席ID

	private String rowName; //行名
	private int seatNumber; //座席番号

	@NotBlank
	@Size(max = 100)
	private String customerName; //予約者名

	private String reservedAt; //予約日時

	//コンストラクタ
	public Reservation() {
	}

	//ゲッターセッター
	public Long getReservationId() {
		return reservationId;
	}
	public void setReservationId(Long reservationId) {
		this.reservationId = reservationId;
	}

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

	public Long getSeatId() {
		return seatId;
	}
	public void setSeatId(Long seatId) {
		this.seatId = seatId;
	}

	public String getRowName() {
		return rowName;
	}
	public void setRowName(String rowName) {
		this.rowName = rowName;
	}

	public int getSeatNumber() {
		return seatNumber;
	}
	public void setSeatNumber(int seatNumber) {
		this.seatNumber = seatNumber;
	}

	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getReservedAt() {
		return reservedAt;
	}
	public void setReservedAt(String reservedAt) {
		this.reservedAt = reservedAt;
	}
}