package com.adlg.apirestact.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.adlg.apirestact.dto.CategoryDTO;
import com.adlg.apirestact.entity.Category;
import com.adlg.apirestact.exceptions.BadRequestException;
import com.adlg.apirestact.exceptions.ResourceNotFoundException;
import com.adlg.apirestact.mapper.CategoryMapper;
import com.adlg.apirestact.repository.RepoCategory;

@Service
public class SvcCategoryImp implements SvcCategory
{
	@Autowired
	private RepoCategory repoCategory;

	@Autowired 
	private CategoryMapper categoryMapper;
	
	@Override
	public CategoryDTO createCategory(CategoryDTO category) {
		if(repoCategory.existsByName(category.getName()))
			throw new BadRequestException("A category with that name already exists");
		
		Category categorySave = repoCategory.save(categoryMapper.toEntity(category));
		return categoryMapper.toDto(categorySave);
	}

	@Override
	public List<CategoryDTO> listCategories() {
		List<Category> categories = repoCategory.findAll();
		return categories.stream().map(categoryMapper::toDto).collect(Collectors.toList());
	}

	@Override
	public Optional<CategoryDTO> getCategoryById(Long id) {
		Optional<Category> category = repoCategory.findById(id); 
		return category.map(categoryMapper::toDto);
	}

	@Override
	public CategoryDTO updateCategory(Long id, CategoryDTO category) {
		Category categoryExisting = repoCategory.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Category not found"));
		
		categoryExisting.setName(category.getName());
		Category categoryUpdated = repoCategory.save(categoryExisting);
		return categoryMapper.toDto(categoryUpdated);
	}

	@Override
	public void deleteCategory(Long id) {
		Optional<Category> categoryExisting = repoCategory.findById(id);
		if(!categoryExisting.isPresent())
			throw new ResourceNotFoundException("Category not found to delete");
		repoCategory.deleteById(id);
	}

}
