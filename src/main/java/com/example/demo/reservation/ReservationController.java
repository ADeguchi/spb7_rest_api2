package com.example.demo.reservation;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;

@CrossOrigin //別サーバー(クロスオリジン)からのアクセス許可
@RestController
@RequestMapping("/api1/reservations")
public class ReservationController {
	private final ReservationRepository reservationRepository;

	//コンストラクタ
	public ReservationController(ReservationRepository reservationRepository) {
		this.reservationRepository = reservationRepository;
	}

	//テストAPI
	@Operation(summary = "予約のテスト")
	@GetMapping("/")
	public Reservation test() {
		Reservation reservation = new Reservation();
		reservation.setReservationId((long)1);
		reservation.setMovieId((long)1);
		reservation.setMovieTitle("Java Wars");
		reservation.setSeatId((long)1);
		reservation.setRowName("A");
		reservation.setSeatNumber(1);
		reservation.setCustomerName("予約者サンプル");
		reservation.setReservedAt("2026-06-10 09:00");
		return reservation;
	}

	//予約全件検索GETメソッド("/view")API
	@Operation(summary = "予約の全件検索")
	@GetMapping("/view")
	public List<Reservation> getMethod() {
		return reservationRepository.findAll();
	}

	//予約者名検索GETメソッド("/search")API
	@Operation(summary = "予約者名検索")
	@GetMapping("/search")
	public List<Reservation> searchMethod(@RequestParam String customerName) {
		return reservationRepository.searchByCustomerName(customerName);
	}

	//予約登録POSTメソッド("/create")API
	@Operation(summary = "予約の登録")
	@PostMapping("/create")
	public String postMethod(@Valid @RequestBody Reservation reservation) {
		return reservationRepository.insertDb(reservation);
	}

	//予約変更PUTメソッド("/update/{reservationId}")API
	@Operation(summary = "予約者名の変更")
	@PutMapping("/update/{reservationId}")
	public void putMethod(@PathVariable Long reservationId, @Valid @RequestBody Reservation reservation) {
		reservationRepository.updateDb(reservationId, reservation);
	}

	//予約削除DELETEメソッド("/del/{reservationId}")API
	@Operation(summary = "予約のキャンセル")
	@DeleteMapping("/del/{reservationId}")
	public void deleteMethod(@PathVariable Long reservationId) {
		reservationRepository.deleteDb(reservationId);
	}
}