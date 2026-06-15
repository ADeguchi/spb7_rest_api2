package com.example.demo.movie;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;

@CrossOrigin //別サーバー(クロスオリジン)からのアクセス許可
@RestController
@RequestMapping("/api1/movies")
public class MovieController {
	private final MovieRepository movieRepository;

	//コンストラクタ
	public MovieController(MovieRepository movieRepository) {
		this.movieRepository = movieRepository;
	}

	//映画全件検索GETメソッド("/view")API
	@Operation(summary = "映画の全件検索")
	@GetMapping("/view")
	public List<Movie> getMethod() {
		return movieRepository.findAll();
	}
}