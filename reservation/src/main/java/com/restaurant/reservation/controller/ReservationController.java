package com.restaurant.reservation.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.restaurant.reservation.model.ReservationEntity;
import com.restaurant.reservation.repo.ReservationRepo;

@RestController
public class ReservationController {
	@Autowired
	ReservationRepo repository;

//	http://localhost:8081/book
	@PostMapping("/book")
	ReservationEntity bookTable(@RequestBody ReservationEntity repo) {
		return repository.save(repo);
	}
//	http://localhost:8081/getreservation
	@GetMapping("/getreservation")
	List<ReservationEntity> getAllReservation() {
		return repository.findAll();
	}
//	http://localhost:8081/getreservationbuId/2
	@GetMapping("/getreservationbyId/{id}")
	ReservationEntity getReservationById(@PathVariable int id) {
		return repository.findById(id).orElseThrow();
	}
//	http://localhost:8081/update/3
	@PutMapping("/update/{id}")
	ReservationEntity updateReservationById(@RequestBody ReservationEntity repo, @PathVariable int id) {

		repo.setReservationId(id);
		return repository.save(repo);
	}
//	http://localhost:8081/delete/3
	@DeleteMapping("/delete/{id}")
	String deleteReservation(@PathVariable int id) {
		repository.deleteById(id);
		return "Reservation Deleted";
	}
}
