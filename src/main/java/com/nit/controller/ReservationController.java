package com.nit.controller;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.nit.entity.Reservation;
import com.nit.service.ReservationService;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {
	
	@Autowired
	ReservationService serviceReservation;
	
	@GetMapping
	List<Reservation> getAllReservation() {
		return serviceReservation.getAllReservations();
	}
	
	@GetMapping("/{id}")
	public void getReservationById(@PathVariable Long id) {
		serviceReservation.getReservationById(id);
	}
	
	@PostMapping
	public void saveReservation(@RequestBody Reservation reservation) {
		serviceReservation.saveReservation(reservation);
	}
	
	@PutMapping("/{id}")
	public void updateReservation(@PathVariable Long id,@RequestBody Reservation reservation) {
		serviceReservation.updateReservation(id, reservation);
	}
	
	@DeleteMapping("/{id}")
	public void deleteReservationById(@PathVariable Long id) {
		serviceReservation.deleteReservationById(id);
	}
}
