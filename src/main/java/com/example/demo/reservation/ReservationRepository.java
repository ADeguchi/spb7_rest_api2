package com.example.demo.reservation;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ReservationRepository {
	//jdbcTemplate
	private final JdbcTemplate jdbcTemplate;

	//コンストラクタ
	public ReservationRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	//GETメソッド用予約データ全件検索("/view")
	public List<Reservation> findAll() {
		//検索用SQL
		String sql = "SELECT r.reservation_id, r.movie_id, m.movie_title, "
				   + "r.seat_id, s.row_name, s.seat_number, "
				   + "r.customer_name, r.reserved_at "
				   + "FROM reservation r "
				   + "INNER JOIN movie m ON r.movie_id = m.movie_id "
				   + "INNER JOIN seat s ON r.seat_id = s.seat_id "
				   + "ORDER BY r.reservation_id DESC";

		//検索処理
		List<Map<String, Object>> resultDb1 = jdbcTemplate.queryForList(sql);

		//結果の返却
		return convertToList(resultDb1);
	}

	//GETメソッド用予約者名検索("/search")
	public List<Reservation> searchByCustomerName(String customerName) {
		//検索用SQL
		String sql = "SELECT r.reservation_id, r.movie_id, m.movie_title, "
				   + "r.seat_id, s.row_name, s.seat_number, "
				   + "r.customer_name, r.reserved_at "
				   + "FROM reservation r "
				   + "INNER JOIN movie m ON r.movie_id = m.movie_id "
				   + "INNER JOIN seat s ON r.seat_id = s.seat_id "
				   + "WHERE r.customer_name LIKE ? "
				   + "ORDER BY r.reservation_id DESC";

		//検索処理
		List<Map<String, Object>> resultDb1 =
				jdbcTemplate.queryForList(sql, "%" + customerName + "%");

		System.out.println("予約者名: " + customerName + " で検索");
		//結果の返却
		return convertToList(resultDb1);
	}

	//POSTメソッド用データ1件登録
	public String insertDb(Reservation reservation) {
		//二重予約チェック
		if(existsReservation(reservation.getMovieId(), reservation.getSeatId())) {
			System.out.println("予約済みの座席のため登録不可");
			return "予約済みの座席です。";
		}

		//登録SQL
		String sql = "INSERT INTO reservation "
				   + "(movie_id, seat_id, customer_name, reserved_at) "
				   + "VALUES (?, ?, ?, ?)";

		//予約日時作成
		String reservedAt = LocalDateTime.now()
				.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

		//登録処理実行
		jdbcTemplate.update(sql,
				reservation.getMovieId(),
				reservation.getSeatId(),
				reservation.getCustomerName(),
				reservedAt);

		System.out.println("CustomerName: " + reservation.getCustomerName() + " を予約登録");
		return "予約しました。";
	}

	//PUTメソッド用予約者名変更
	public void updateDb(Long reservationId, Reservation reservation) {
		//変更用SQL
		String sql = "UPDATE reservation SET customer_name = ? WHERE reservation_id = ?";
		//変更処理
		jdbcTemplate.update(sql, reservation.getCustomerName(), reservationId);
		System.out.println("ReservationID: " + reservationId + " を変更");
	}

	//DELETEメソッド用データ1件削除
	public void deleteDb(Long reservationId) {
		//削除SQL
		String sql = "DELETE FROM reservation WHERE reservation_id = ?";
		//削除処理実行
		jdbcTemplate.update(sql, reservationId);
		System.out.println("ReservationID: " + reservationId + " を削除");
	}

	//指定された映画と座席が予約済みか確認
	public boolean existsReservation(Long movieId, Long seatId) {
		//件数確認用SQL
		String sql = "SELECT COUNT(*) FROM reservation WHERE movie_id = ? AND seat_id = ?";
		//件数取得
		Integer count = jdbcTemplate.queryForObject(sql, Integer.class, movieId, seatId);
		//1件以上あれば予約済み
		return count != null && count > 0;
	}

	//検索結果をList<Reservation>に変換
	private List<Reservation> convertToList(List<Map<String, Object>> resultDb1) {
		//検索結果保持用
		List<Reservation> resultDb2 = new ArrayList<Reservation>();

		//検索結果ピックアップ
		for(Map<String, Object> result: resultDb1) {
			Reservation reservation = new Reservation();
			reservation.setReservationId(((Number)result.get("reservation_id")).longValue());
			reservation.setMovieId(((Number)result.get("movie_id")).longValue());
			reservation.setMovieTitle((String)result.get("movie_title"));
			reservation.setSeatId(((Number)result.get("seat_id")).longValue());
			reservation.setRowName((String)result.get("row_name"));
			reservation.setSeatNumber(((Number)result.get("seat_number")).intValue());
			reservation.setCustomerName((String)result.get("customer_name"));
			reservation.setReservedAt((String)result.get("reserved_at"));

			//resultDb2に結果を保存
			resultDb2.add(reservation);
		}
		System.out.println("予約検索");
		//結果の返却
		return resultDb2;
	}
}
