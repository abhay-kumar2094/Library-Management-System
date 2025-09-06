package com.nit.dao;

import java.util.*;

import com.nit.entity.Publisher;

public interface PublisherDao {

	List<Publisher> getAllPublishers();
	
	void savePublisher(Publisher publisher);
	
	Publisher getPublisherById(Long Id);
	
	void deletePublisherById(Long Id);
	
	void updatePublisher(Long Id,Publisher publisher);
}
