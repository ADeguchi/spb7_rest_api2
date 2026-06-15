package com.example.demo.seat;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class SeatRepository {
	//jdbcTemplate
	private final JdbcTemplate jdbcTemplate;

	//コンストラクタ
	public SeatRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	//GETメソッド用座席データ検索("/view/{movieId}")
	public List<Seat> findByMovieId(Long movieId) {
		//検索用SQL
		//選択された映画IDに対して、各座席が予約済みかどうかを調べる
		String sql = "SELECT s.seat_id, s.row_name, s.seat_number, "
				   + "CASE WHEN r.reservation_id IS NULL THEN FALSE ELSE TRUE END AS reserved "
				   + "FROM seat s "
				   + "LEFT OUTER JOIN reservation r "
				   + "ON s.seat_id = r.seat_id AND r.movie_id = ? "
				   + "ORDER BY s.row_name, s.seat_number";

		//検索処理
		List<Map<String, Object>> resultDb1 = jdbcTemplate.queryForList(sql, movieId);

		//検索結果保持用
		List<Seat> resultDb2 = new ArrayList<Seat>();

		//検索結果ピックアップ
		for(Map<String, Object> result: resultDb1) {
			Seat seat = new Seat();
			seat.setSeatId(((Number)result.get("seat_id")).longValue());
			seat.setRowName((String)result.get("row_name"));
			seat.setSeatNumber(((Number)result.get("seat_number")).intValue());
			seat.setReserved((Boolean)result.get("reserved"));

			//resultDb2に結果を保存
			resultDb2.add(seat);
		}
		System.out.println("MovieID: " + movieId + " の座席検索");
		//結果の返却
		return resultDb2;
	}
}