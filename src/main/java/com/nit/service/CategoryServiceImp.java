package com.nit.service;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.nit.dao.CategoryDao;
import com.nit.entity.Category;

@Service
public class CategoryServiceImp implements CategoryService{
	
	@Autowired
	CategoryDao categoryDao;
	
	@Override
	@Transactional(readOnly=true)
	public List<Category> getAllCategories() {
		return categoryDao.getAllCategories();
	}

	@Override
	@Transactional
	public void saveCategory(Category category) {
		categoryDao.savaCategory(category);
	}

	@Override
	@Transactional(readOnly=true)
	public Category getCategoryById(Long Id) {
		return categoryDao.getCategoryById(Id);
	}

	@Override
	@Transactional
	public void deleteCategoryById(Long Id) {
		categoryDao.deleteCategoryById(Id);
	}
	@Override
	@Transactional
	public void updateCategory(Long Id,Category category) {
		categoryDao.updateCategory(Id, category);
	}
}
