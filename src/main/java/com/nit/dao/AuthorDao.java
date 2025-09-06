package com.nit.dao;

import java.util.*;

import com.nit.entity.Author;

public interface AuthorDao {
	
	List<Author> getAllAuthors();
	
	void saveAuthor(Author author);
	
	Author getAuthorById(Long authorId);
	
	void deleteAuthorById(Long authorId);
	
	void updateAuthorByid(Long Id,Author author);
	
}
