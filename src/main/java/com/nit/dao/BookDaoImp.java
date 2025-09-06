package com.nit.dao;

import java.util.*;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.nit.entity.Book;
@Repository
public class BookDaoImp implements BookDao{
	
	@Autowired
	SessionFactory factory;
	
	@Override
	public List<Book> getAllBooks() {
		try(Session session=factory.openSession()) {
		Query<Book> query=session.createQuery("FROM Book",Book.class);
		return query.list();
		
		}
	}

	@Override
	public void saveBook(Book book) {
		Transaction tx=null;
		try(Session session=factory.openSession()) {
			tx=session.beginTransaction();
			session.saveOrUpdate(book);
			tx.commit();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public List<Book> getBookById(Long Id) {
		ArrayList<Book> bookById=new ArrayList<Book>();
		Transaction tx=null;
		try(Session session=factory.openSession()) {
			tx=session.beginTransaction();
			Query<Book> query=session.createQuery("FROM Book",Book.class);
			List<Book> books=query.list();
			for(Book book:books) {
				if(book.getBookId()==Id) {
					bookById.add(book);
				}
			}
			tx.commit();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return bookById;
	}

	@Override
	public void deleteBookById(Long bookId) {
		Transaction tx=null;
		try(Session session=factory.openSession()) {
			tx=session.beginTransaction();
			Query<Book> query=session.createQuery("FROM Book",Book.class);
			List<Book> allBooks=query.list();
			for(Book book:allBooks) {
				if(book.getBookId()==bookId) {
					session.delete(book);
				}
			}
			tx.commit();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void updateBookById(Long Id, Book book) {
		Transaction tx=null;
		try(Session session=factory.openSession()) {
			tx=session.beginTransaction();
			Query<Book> query=session.createQuery("FROM Book",Book.class);
			for(Book books:query.list()) {
				if(books.getBookId()==Id) {
					books.setAvailableCopies(book.getAvailableCopies());
					books.setBookName(book.getBookName());
					books.setTotalCopies(book.getTotalCopies());
					session.saveOrUpdate(books);
				}
			}
			tx.commit();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}


}
