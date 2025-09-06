package com.nit.dao;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.nit.entity.Author;

@Repository
public class AuthorDaoImp implements AuthorDao{
	
	@Autowired
	SessionFactory factory;
	
	@Override
	public List<Author> getAllAuthors() {
		try(Session session=factory.openSession()) {
			Query<Author> query=session.createQuery("FROM Author",Author.class);
			return query.list();
		}
		
	}

	@Override
	public void saveAuthor(Author author) {
		Transaction tx;
		try(Session session=factory.openSession()) {
			tx=session.beginTransaction();
			session.saveOrUpdate(author);
			tx.commit();
		}
		
	}

	@Override
	public Author getAuthorById(Long authorId) {
		Author author=null;
		try(Session session=factory.openSession()) {
			Query<Author> query=session.createQuery("FROM Author",Author.class);	
			for(Author authors:query.list()) {
				if(authors.getAuthorId().equals(authorId)) {
					author=authors;
				}
			}
		
		}
		return author;
	}

	@Override
	  public void deleteAuthorById(Long authorId) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            Author author = session.get(Author.class, authorId);
            if (author != null) {
                session.delete(author);
            }
            tx.commit();
        }


}

	@Override
	public void updateAuthorByid(Long Id,Author author) {
		Transaction tx=null;
		try(Session session=factory.openSession()) {
			tx=session.beginTransaction();
			Query<Author> query=session.createQuery("FROM Author",Author.class);
			for(Author authors:query.list()) {
				if(authors.getAuthorId().equals(Id)) {
					authors.setAuthorName(author.getAuthorName());
					authors.setAuthorBio(author.getAuthorBio());
					session.saveOrUpdate(authors);
				}
			}
			tx.commit();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}
}
