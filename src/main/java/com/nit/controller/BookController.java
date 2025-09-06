package com.nit.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.entity.Book;
import com.nit.service.BookServiceImp;

@RestController
@RequestMapping("/api/books")
public class BookController {
	
	@Autowired
	BookServiceImp service;
	
	@GetMapping
	public List<Book> getAllBooks() {
		return service.getAllBooks();
	}
	
	@GetMapping("/{id}")
	public List<Book> getBookById(@PathVariable Long id) {
		return service.getBookById(id);
		
	}
	
	@PostMapping 
	public void saveBook(@RequestBody Book book) {
		service.saveBook(book);
		
	}
	
	@PutMapping("/{id}")
	public void updateBookById(@PathVariable Long id, @RequestBody Book book) {
		service.updateBookById(id, book);
	}
	
	@DeleteMapping("/{id}")
	public void deleteBookById(@PathVariable Long id) {
		service.deleteBookById(id);
	}
}
