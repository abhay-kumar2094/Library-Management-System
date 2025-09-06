package com.nit.dao;

import java.util.List;

import com.nit.entity.User;

public interface UserDao {
	
	List<User> getAllUsers();
	
	void saveUserById(User user);
	
	User getUserById(Long Id);
	
	void deleteUserById(Long Id);
	
	void update(Long Id,User user);
}
