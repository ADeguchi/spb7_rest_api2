package com.example.demo.seat;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

//JSONの記述順を決めておく
@JsonPropertyOrder({
	"seatId",
	"rowName",
	"seatNumber",
	"reserved"
})

public class Seat {
	//項目定義
	private Long seatId; //座席ID
	private String rowName; //行名
	private int seatNumber; //座席番号
	private Boolean reserved; //予約済みかどうか

	//コンストラクタ
	public Seat() {
	}

	//ゲッターセッター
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

	public Boolean getReserved() {
		return reserved;
	}
	public void setReserved(Boolean reserved) {
		this.reserved = reserved;
	}
}
