package com.nit.service;

import java.util.List;

import com.nit.entity.Publisher;

public interface PublisherService {
	
	List<Publisher> getAllPublishers();
	
	void savePublisher(Publisher publisher);
	
	Publisher getPublisherById(Long Id);
	
	void deletePublisher(Long Id);
	
	void updatePublisher(Long Id,Publisher publisher);
}
