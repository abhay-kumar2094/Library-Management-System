package com.nit.dao;

import java.util.*;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.nit.entity.BorrowRecord;
@Repository
public class BorrowRecordImp implements BorrowRecordDao{
	
	@Autowired
	SessionFactory factory;
	
	@Override
	public List<BorrowRecord> getAllBorrowRecords() {
		Session session=factory.openSession();
		List<BorrowRecord> allRecords=new ArrayList<BorrowRecord>();
		try{
			Query<BorrowRecord> query=session.createQuery("FROM BorrowRecord",BorrowRecord.class);
			 allRecords=query.list();
		}
		finally {
			if(session!=null) {
				session.close();
			}
		}
		return allRecords;
	}

	@Override
	public void saveBorrowRecord(BorrowRecord borrowRecord) {
		Transaction tx=null;
		try(Session session=factory.openSession()) {
			tx=session.beginTransaction();
			session.saveOrUpdate(borrowRecord);
			tx.commit();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public BorrowRecord getBorrowRecordById(Long Id) {
		
		BorrowRecord borrowRecord=null;
		try(Session session=factory.openSession()) {
			Query<BorrowRecord> query=session.createQuery("FROM BorrowRecord",BorrowRecord.class);
			List<BorrowRecord> records=query.list();
			for(BorrowRecord record:records) {
				if(record.getBorrowId()==Id) {
					borrowRecord=record;
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return borrowRecord;
	}

	@Override
	public void deleteBorrowRecordById(Long borrowRecordId) {
		
		Transaction tx=null;
		try(Session session=factory.openSession()) {
			tx=session.beginTransaction();
			Query<BorrowRecord> query=session.createQuery("FROM BorrowRecord",BorrowRecord.class);
			List<BorrowRecord> allborrowRecords=query.list();
			for(BorrowRecord borrowRecord:allborrowRecords) {
				if(borrowRecord.getBorrowId()==borrowRecordId) {
					session.delete(borrowRecord);
				}
			}
			tx.commit();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void updateBorroRecord(Long Id, BorrowRecord borrowRecord) {
		Transaction tx=null;
		try(Session session=factory.openSession()) {
			tx=session.beginTransaction();
			Query<BorrowRecord> query=session.createQuery("FROM BorrowRecord",BorrowRecord.class);
			for(BorrowRecord borrowRecords:query.list()) {
				if(borrowRecords.getBorrowId().equals(Id)) {
					borrowRecords.setDueDate(borrowRecord.getDueDate());
					borrowRecords.setIssueDate(borrowRecord.getIssueDate());
					borrowRecords.setReturnDate(borrowRecord.getReturnDate());
					session.update(borrowRecords);
				}
			}
			tx.commit();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

}
