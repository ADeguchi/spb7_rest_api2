package com.example.demo.movie;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class MovieRepository {
	//jdbcTemplate
	private final JdbcTemplate jdbcTemplate;

	//コンストラクタ
	public MovieRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	//GETメソッド用映画データ全件検索("/view")
	public List<Movie> findAll() {
		//検索用SQL
		String sql = "SELECT movie_id, movie_title, screen_name, start_time "
				   + "FROM movie ORDER BY movie_id";

		//検索処理
		List<Map<String, Object>> resultDb1 = jdbcTemplate.queryForList(sql);

		//検索結果保持用
		List<Movie> resultDb2 = new ArrayList<Movie>();

		//検索結果ピックアップ
		for(Map<String, Object> result: resultDb1) {
			Movie movie = new Movie();
			movie.setMovieId(((Number)result.get("movie_id")).longValue());
			movie.setMovieTitle((String)result.get("movie_title"));
			movie.setScreenName((String)result.get("screen_name"));
			movie.setStartTime((String)result.get("start_time"));

			//resultDb2に結果を保存
			resultDb2.add(movie);
		}
		System.out.println("映画全件検索");
		//結果の返却
		return resultDb2;
	}
}