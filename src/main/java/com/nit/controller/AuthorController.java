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

import com.nit.entity.Author;
import com.nit.service.AuthorService;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {
	@Autowired
	AuthorService service;
	

    @GetMapping
    public List<Author> getAllAuthors() {
        return service.getAllAuthors();
    }

    @GetMapping("/{id}")
    public Author getAuthorById(@PathVariable Long id) {
        return service.getAuthorById(id);
    }

    @PostMapping
    public Author createAuthor(@RequestBody Author author) {
    	service.saveAuthor(author);
        return author;
    }
    
    @PutMapping("/{id}")
    public void updateAuthor(@PathVariable Long id,@RequestBody Author author) {
    	service.updateAuthorByid(id, author);
    }
    
    @DeleteMapping("/{id}")
    public void deleteAuthorById(@PathVariable Long id) {
    	service.deleteAuthorById(id);
    }
    
//    For Storing Multiple Records
//    @PostMapping
//    public String saveListOfAuthors(@RequestBody List<Author> authors) {
//    	for(Author listAuthor:authors) {
//    		service.saveAuthor(listAuthor);
//    	}
//    	
//    	return "Data Saved sucessfully";
//    }
}
