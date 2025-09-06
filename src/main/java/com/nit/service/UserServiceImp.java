package com.nit.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.nit.dao.UserDao;
import com.nit.entity.User;

@Service
public class UserServiceImp implements UserService{
	
	@Autowired
	UserDao userDao;
	
	@Override
	@Transactional(readOnly=true)
	public List<User> getAllUsers() {
		return userDao.getAllUsers();
	}

	@Override
	@Transactional
	public void saveUser(User user) {
		userDao.saveUserById(user);
	}

	@Override
	@Transactional(readOnly=true)
	public User getUserById(Long Id) {
		return userDao.getUserById(Id);
	}

	@Override
	@Transactional
	public void deleteUserbyId(Long Id) {
		userDao.deleteUserById(Id);
	}

	@Override
	@Transactional
	public void updateUser(Long Id, User user) {
		userDao.update(Id, user);
		
	}

}
