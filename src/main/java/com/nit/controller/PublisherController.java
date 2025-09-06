package com.nit.controller;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.nit.entity.Publisher;
import com.nit.service.PublisherService;

@RestController
@RequestMapping("/api/publishers")
public class PublisherController {
	
	@Autowired
	PublisherService publisherService;
	
	@GetMapping
	public List<Publisher> getAllPublishers() {
		return publisherService.getAllPublishers();
	}
	
	@GetMapping("/{id}")
	public Publisher getPublisherById(@PathVariable Long id) {
		return publisherService.getPublisherById(id);
	}
	
	@PostMapping
	public void savePublisher(@RequestBody Publisher publisher) {
		publisherService.savePublisher(publisher);
	}
	
	@PutMapping("/{id}")
	public void updatePublisher(@PathVariable Long id,@RequestBody Publisher publisher) {
		publisherService.updatePublisher(id, publisher);
	}
	
	@DeleteMapping("/{id}")
	public void deletePublisherById(Long id) {
		publisherService.deletePublisher(id);
	}
}
