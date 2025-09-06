package com.nit.dao;

import java.util.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.nit.entity.Reservation;

@Repository
public class ReservationDaoImp implements ReservationDao{
	
	@Autowired
	SessionFactory factory;
	
	public List<Reservation> getAllReservations() {
		List<Reservation> allReservation=null;
		try(Session session=factory.openSession()) {
			Query<Reservation> query=session.createQuery("FROM Reservation",Reservation.class);
			allReservation=query.list();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return allReservation;
	}
	
	public void saveReservation(Reservation reservation) {
		Transaction tx=null;
		try(Session session=factory.openSession()) {
			tx=session.beginTransaction();
			session.saveOrUpdate(reservation);
			tx.commit();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public Reservation getReservationById(Long Id) {
		Reservation reservation=null;
		try(Session session=factory.openSession()) {
			Query<Reservation> query=session.createQuery("FROM Reservation",Reservation.class);
			for(Reservation reservations:query.list()) {
				if(reservations.getReservationId().equals(Id)) {
					reservation=reservations;
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return reservation;
	}
	
	public void deleteReservationById(Long Id) {
		Transaction tx=null;
		try(Session session=factory.openSession()) {
			tx=session.beginTransaction();
			Query<Reservation> query=session.createQuery("FROM Reservation",Reservation.class);
			for(Reservation reservation:query.list()) {
				if(reservation.getReservationId().equals(Id)) {
					session.delete(reservation);
				}
			}
			tx.commit();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void updateReservation(Long Id, Reservation reservation) {
		Transaction tx=null;
		try(Session session=factory.openSession()) {
			tx=session.beginTransaction();
			Query<Reservation> query=session.createQuery("FROM Reservation",Reservation.class);
			for(Reservation reservations:query.list()) {
				if(reservations.getReservationId().equals(Id)) {
					reservations.setReservationDate(reservation.getReservationDate());
					reservations.setFulfilled(false);
					session.update(reservations);
				}
			}
			tx.commit();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}
}
