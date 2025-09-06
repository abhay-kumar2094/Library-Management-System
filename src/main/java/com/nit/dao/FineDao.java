package com.nit.dao;

import java.util.*;

import com.nit.entity.Fine;

public interface FineDao {

		List<Fine> getAllFines();
		
		Fine getFineById(Long Id);
		
		void saveFine(Fine fine);
		
		void deleteFineById(Long Id);
		
		void updateFine(Long Id,Fine fine);
		
}
