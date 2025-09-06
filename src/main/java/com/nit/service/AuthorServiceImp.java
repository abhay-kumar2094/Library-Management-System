package com.nit.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nit.dao.AuthorDao;
import com.nit.entity.Author;
@Service
public class AuthorServiceImp implements AuthorService{
	
	@Autowired
	AuthorDao authordao;
	
	@Override
	@Transactional(readOnly = true)
	public List<Author> getAllAuthors() {
		return authordao.getAllAuthors();
	}

	@Override
	@Transactional
	public void saveAuthor(Author author) {
		authordao.saveAuthor(author);
	}

	@Override
	@Transactional(readOnly = true)
	public Author getAuthorById(Long authorId) {
		return authordao.getAuthorById(authorId);
	}

	@Override
	public void deleteAuthorById(Long authorId) {
		authordao.deleteAuthorById(authorId);
	}

	@Override
	@Transactional
	public void updateAuthorByid(Long Id, Author author) {
		authordao.updateAuthorByid(Id, author);
	}
}
