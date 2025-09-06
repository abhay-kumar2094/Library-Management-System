package com.nit.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.nit.dao.ReservationDao;
import com.nit.entity.Reservation;

@Service
public class ReservationServiceImp implements ReservationService{
	
	@Autowired
	ReservationDao reservationDao;
	
	@Override
	@Transactional(readOnly=true)
	public List<Reservation> getAllReservations() {
		return reservationDao.getAllReservations();
	}

	@Override
	@Transactional
	public void saveReservation(Reservation reservation) {
		reservationDao.saveReservation(reservation);
	}

	@Override
	@Transactional(readOnly=true)
	public Reservation getReservationById(Long Id) {
		return reservationDao.getReservationById(Id);
	}

	@Override
	@Transactional
	public void deleteReservationById(Long Id) {
		reservationDao.deleteReservationById(Id);
	}

	@Override
	@Transactional
	public void updateReservation(Long Id, Reservation reservation) {
		reservationDao.updateReservation(Id, reservation);
	}

}
