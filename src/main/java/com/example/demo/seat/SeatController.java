package com.example.demo.seat;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;

@CrossOrigin //別サーバー(クロスオリジン)からのアクセス許可
@RestController
@RequestMapping("/api1/seats")
public class SeatController {
	private final SeatRepository seatRepository;

	//コンストラクタ
	public SeatController(SeatRepository seatRepository) {
		this.seatRepository = seatRepository;
	}

	//座席検索GETメソッド("/view/{movieId}")API
	@Operation(summary = "映画ごとの座席検索")
	@GetMapping("/view/{movieId}")
	public List<Seat> getMethod(@PathVariable Long movieId) {
		return seatRepository.findByMovieId(movieId);
	}
}