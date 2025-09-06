package com.nit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nit.dao.BookDao;
import com.nit.entity.Book;
@Service
public class BookServiceImp implements BookService{
	
	@Autowired
	BookDao bookDao;
	
	@Override
	@Transactional(readOnly=true)
	public List<Book> getAllBooks() {
		return bookDao.getAllBooks();
	}

	@Override
	@Transactional
	public void saveBook(Book book) {
		bookDao.saveBook(book);
	}

	@Override
	@Transactional(readOnly = true)
	public List<Book> getBookById(Long bookId) {
		return bookDao.getBookById(bookId);
	}

	@Override
	@Transactional
	public void deleteBookById(Long bookId) {
		bookDao.deleteBookById(bookId);	
	}

	@Override
	@Transactional
	public void updateBookById(Long Id, Book book) {
		bookDao.updateBookById(Id, book);
	}

}
