package com.adlg.apirestact.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.adlg.apirestact.dto.CategoryDTO;
import com.adlg.apirestact.entity.Category;

@Component
public class CategoryMapper {
	
	@Autowired
	private ModelMapper modelMapper;
	
	public Category toEntity(CategoryDTO categoryDTO)
	{
		return modelMapper.map(categoryDTO, Category.class);
	}
	
	public CategoryDTO toDto(Category category)
	{
		return modelMapper.map(category, CategoryDTO.class);
	}
}
