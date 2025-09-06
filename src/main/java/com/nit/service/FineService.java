package com.nit.service;

import java.util.*;

import com.nit.entity.Fine;

public interface FineService {
	
	List<Fine> getAllFines();
	
	void saveFine(Fine fine);
	
	Fine getFineById(Long Id);
	
	void deleteFineById(Long Id);
	
	void updateFine(Long Id,Fine fine);
}
