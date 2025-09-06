package com.nit.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.nit.dao.PublisherDao;
import com.nit.entity.Publisher;

@Service
public class PublisherServiceImp implements PublisherService{
	
	@Autowired
	PublisherDao publisherDao;
	
	@Override
	@Transactional(readOnly=true)
	public List<Publisher> getAllPublishers() {
		return publisherDao.getAllPublishers();
	}

	@Override
	@Transactional
	public void savePublisher(Publisher publisher) {
		publisherDao.savePublisher(publisher);
	}

	@Override
	@Transactional(readOnly=true)
	public Publisher getPublisherById(Long Id) {
		return publisherDao.getPublisherById(Id);
	}

	@Override
	@Transactional
	public void deletePublisher(Long Id) {
		publisherDao.deletePublisherById(Id);	
	}

	@Override
	@Transactional
	public void updatePublisher(Long Id, Publisher publisher) {
		publisherDao.updatePublisher(Id, publisher);
		
	}

}
