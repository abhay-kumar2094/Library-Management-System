package com.nit.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.nit.entity.Publisher;
@Repository
public class PublisherDaoImp implements PublisherDao{
	
	@Autowired
	SessionFactory factory;
	
	@Override
	public List<Publisher> getAllPublishers() {
		List<Publisher> allPublisher=null;
		try(Session session=factory.openSession()) {
			Query<Publisher> query=session.createQuery("FROM Publisher",Publisher.class);
			allPublisher=query.list();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return allPublisher;
	}

	@Override
	public void savePublisher(Publisher publisher) {
		Transaction tx=null;
		try(Session session=factory.openSession()) {
			tx=session.beginTransaction();
			session.saveOrUpdate(publisher);
			tx.commit();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public Publisher getPublisherById(Long Id) {
		Publisher publisher=null;
		try(Session session=factory.openSession()) {
			Query<Publisher> query=session.createQuery("FROM Publisher",Publisher.class);
			for(Publisher publish:query.list()) {
				if(publish.getPublisherId().equals(Id)) {
					publisher=publish;
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return publisher;
	}

	@Override
	public void deletePublisherById(Long Id) {
		Transaction tx=null;
		try(Session session=factory.openSession()) {
			tx=session.beginTransaction();
			Query<Publisher> query=session.createQuery("FROM Publisher",Publisher.class);
			for(Publisher publish:query.list()) {
				if(publish.getPublisherId().equals(Id)) {
					session.delete(publish);
				}
			}
			tx.commit();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void updatePublisher(Long Id, Publisher publisher) {
		Transaction tx=null;
		try(Session session=factory.openSession()) {
			tx=session.beginTransaction();
			Query<Publisher> query=session.createQuery("FROM Publisher",Publisher.class);
			for(Publisher publishers:query.list()) {
				if(publishers.getPublisherId().equals(Id)) {
					publishers.setPublisherName(publisher.getPublisherName());
					publishers.setPublisherAddress(publisher.getPublisherAddress());
					session.update(publishers);
				}
			}
			tx.commit();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

}
