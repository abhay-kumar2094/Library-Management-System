package com.nit.dao;

import java.util.List;
import com.nit.entity.Reservation;

public interface ReservationDao {
	
	List<Reservation> getAllReservations();
	
	void saveReservation(Reservation reservation);
	
	Reservation getReservationById(Long Id);
	
	void deleteReservationById(Long Id);
	
	void updateReservation(Long Id,Reservation reservation);
	
}
