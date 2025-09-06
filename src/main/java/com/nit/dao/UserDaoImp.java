package com.nit.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.nit.entity.User;

@Repository
public class UserDaoImp implements UserDao{
	@Autowired
	SessionFactory factory;
	
	@Override
	public List<User> getAllUsers() {
		List<User> allUsers=null;
		try(Session session=factory.openSession()) {
			Query<User> query=session.createQuery("FROM User",User.class);
			allUsers=query.list();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return allUsers;
	}

	@Override
	public void saveUserById(User user) {
		Transaction tx=null;
		try(Session session=factory.openSession()) {
			tx=session.beginTransaction();
			session.saveOrUpdate(user);
			tx.commit();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public User getUserById(Long Id) {
		User user=null;
		try(Session session=factory.openSession()) {
			Query<User> query=session.createQuery("FROM User",User.class);
			for(User usr:query.list()) {
				if(usr.getUserId().equals(Id)) {
					user=usr;
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return user;
	}

	@Override
	public void deleteUserById(Long Id) {
		Transaction tx=null;
		try(Session session=factory.openSession()) {
			tx=session.beginTransaction();
			Query<User> query=session.createQuery("FROM User",User.class);
			for(User usr:query.list()) {
				if(usr.getUserId().equals(Id)) {
					session.delete(usr);
				}
			}
			tx.commit();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void update(Long Id, User user) {
		Transaction tx=null;
		try(Session session=factory.openSession()) {
			tx=session.beginTransaction();
			Query<User> query=session.createQuery("FROM User",User.class);
			for(User users:query.list()) {
				if(users.getUserId().equals(Id)) {
					users.setUserEmail(user.getUserEmail());
					users.setUserName(user.getUserName());
					users.setUserPassword(user.getUserPassword());
					session.update(users);
				}
			}
			tx.commit();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

}
