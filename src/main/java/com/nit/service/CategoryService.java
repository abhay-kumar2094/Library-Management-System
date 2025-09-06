package com.nit.service;

import java.util.*;

import com.nit.entity.Category;

public interface CategoryService {
	
	List<Category> getAllCategories();
	
	void saveCategory(Category category);
	
	Category getCategoryById(Long Id);
	
	void deleteCategoryById(Long Id);
	
	void updateCategory(Long Id,Category category);
}
