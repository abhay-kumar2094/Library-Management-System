package com.nit.dao;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.nit.entity.Fine;

@Repository
public class FineDaoImp implements FineDao{
	
	@Autowired
	SessionFactory factory;
	
	@Override
	public List<Fine> getAllFines() {
		List<Fine> allFines=null;
		try(Session session=factory.openSession()) {
			Query<Fine> query=session.createQuery("FROM Fine",Fine.class);
			allFines=query.list();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return allFines;
	}

	@Override
	public Fine getFineById(Long Id) {
		Fine fine=null;
		try(Session session=factory.openSession()) {
			Query<Fine> query=session.createQuery("FROM Fine",Fine.class);
			for(Fine fines:query.list()) {
				if(fines.getFineId().equals(Id)) {
					fine=fines;
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return fine;
	}

	@Override
	public void saveFine(Fine fine) {
		Transaction tx=null;
		try(Session session=factory.openSession()) {
			tx=session.beginTransaction();
			session.saveOrUpdate(fine);
			tx.commit();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteFineById(Long Id) {
		Transaction tx=null;
		try(Session session=factory.openSession()) {
			tx=session.beginTransaction();
			Query<Fine> query=session.createQuery("FROM Fine",Fine.class);
			for(Fine fines:query.list()) {
				if(fines.getFineId().equals(Id)) {
					session.delete(fines);
				}
			}
			tx.commit();
		}catch(Exception e) {
			e.printStackTrace();
			
		}
		
	}

	@Override
	public void updateFine(Long Id, Fine fine) {
		Transaction tx=null;
		try(Session session=factory.openSession()) {
			tx=session.beginTransaction();
			Query<Fine> query=session.createQuery("FROM Fine",Fine.class);
			for(Fine fines:query.list()) {
				if(fines.getFineId().equals(Id)) {
					fines.setAmount(fine.getAmount());
					fines.setPaid(false);
					session.update(fines);
				}
			}
			tx.commit();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

}
