package com.nit.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.nit.entity.Category;

@Repository
public class CategoryDaoImp implements CategoryDao{
	
	@Autowired
	SessionFactory factory;
	
	@Override
	public List<Category> getAllCategories() {
		List<Category> allCategories=null;
		try(Session session=factory.openSession()) {
			Query<Category> query=session.createQuery("FROM Category",Category.class);
			allCategories=query.list();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return allCategories;
	}

	@Override
	public void savaCategory(Category category) {
		Transaction tx=null;
		try(Session session=factory.openSession()) {
			tx=session.beginTransaction();
			session.saveOrUpdate(category);
			tx.commit();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public Category getCategoryById(Long Id) {
		Category category=null;
		try(Session session=factory.openSession()) {
			Query<Category> query=session.createQuery("FROM Category",Category.class);
			for(Category categoryRecords:query.list()) {
				if(categoryRecords.getCategoryId().equals(Id)) {
					category=categoryRecords;
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return category;
	}

	@Override
	public void deleteCategoryById(Long Id) {
		Transaction tx=null;
		try(Session session=factory.openSession()) {
			tx=session.beginTransaction();
			Query<Category> query=session.createQuery("FROM Category",Category.class);
			for(Category categories:query.list()) {
				if(categories.getCategoryId().equals(Id)) {
					session.delete(categories);
				}
			}
			tx.commit();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void updateCategory(Long Id, Category category) {
		Transaction tx=null;
		try(Session session=factory.openSession()) {
			tx=session.beginTransaction();
			Query<Category> query=session.createQuery("FROM Category",Category.class);
			for(Category categories:query.list()) {
				if(categories.getCategoryId().equals(Id)) {
					categories.setCategoryName(category.getCategoryName());
					session.update(categories);
				}
			}
			tx.commit();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

}
