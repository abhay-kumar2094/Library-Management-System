package com.nit.service;

import java.util.List;

import com.nit.entity.Author;

public interface AuthorService {
	
	List<Author> getAllAuthors();
	
	void saveAuthor(Author author);
	
	Author getAuthorById(Long authorId);
	
	void deleteAuthorById(Long authorId);
	
	void updateAuthorByid(Long Id,Author author);
}
