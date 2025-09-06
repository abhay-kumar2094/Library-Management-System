package com.nit.service;

import java.util.*;

import com.nit.entity.Book;

public interface BookService {
	
	public List<Book>  getAllBooks();
	
	public void saveBook(Book book); 
		
	public List<Book> getBookById(Long Id);
	
	public void deleteBookById(Long bookId);
	
	void updateBookById(Long Id,Book book);
}
