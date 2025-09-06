package com.nit.dao;

import java.util.*;

import com.nit.entity.Category;

public interface CategoryDao {
	
	List<Category> getAllCategories();
	
	void savaCategory(Category category);
	
	Category getCategoryById(Long Id);
	
	void deleteCategoryById(Long Id);
	
	void updateCategory(Long Id,Category category);
}
