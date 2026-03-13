package com.adlg.apirestact.service;

import java.util.List;
import java.util.Optional;

import com.adlg.apirestact.dto.CategoryDTO;

public interface SvcCategory
{
	CategoryDTO createCategory(CategoryDTO category);
	List<CategoryDTO> listCategories();
	Optional<CategoryDTO> getCategoryById(Long id);
	CategoryDTO updateCategory(Long id, CategoryDTO category);
	void deleteCategory(Long id);
}
