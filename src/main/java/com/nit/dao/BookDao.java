package com.nit.dao;

import java.util.*;
import com.nit.entity.Book;

public interface BookDao {
	
	List<Book> getAllBooks();
	
	void saveBook(Book book);
	
	List<Book> getBookById(Long Id);
	
	void deleteBookById(Long bookId);
	
	void updateBookById(Long Id,Book book);
	
}
