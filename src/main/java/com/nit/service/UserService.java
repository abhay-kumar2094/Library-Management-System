package com.nit.service;

import java.util.List;

import com.nit.entity.User;

public interface UserService {
	
	List<User> getAllUsers();
	
	void saveUser(User user);
	
	User getUserById(Long Id);
	
	void deleteUserbyId(Long Id);
	
	void updateUser(Long Id,User user);
}
