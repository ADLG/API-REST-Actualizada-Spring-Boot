package com.adlg.apirestact.controller;

import java.util.List;

import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.adlg.apirestact.dto.CategoryDTO;
import com.adlg.apirestact.exceptions.ResourceNotFoundException;
import com.adlg.apirestact.service.SvcCategory;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/categories")
public class CtrlCategory
{
	@Autowired
	private SvcCategory svcCategory;
	
	@PostMapping
	public ResponseEntity<CategoryDTO> createCategory(@Valid @RequestBody CategoryDTO category) throws BadRequestException
	{
		return new ResponseEntity<>(svcCategory.createCategory(category),HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<CategoryDTO>> listCategories()
	{
		return new ResponseEntity<>(svcCategory.listCategories(),HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<CategoryDTO> listCategoriesById(@PathVariable Long id) throws Exception
	{
		if (svcCategory.getCategoryById(id).isPresent())
			return new ResponseEntity<>(svcCategory.getCategoryById(id).get(),HttpStatus.OK);
		else
			throw new ResourceNotFoundException("Category not found");
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<CategoryDTO> updateCategory(@PathVariable Long id, @RequestBody CategoryDTO category)
	{
		try {
			CategoryDTO updatedCategory = svcCategory.updateCategory(id, category);
			if(updatedCategory != null)
				return new ResponseEntity<>(updatedCategory,HttpStatus.OK);
			else
				throw new ResourceNotFoundException("Category not found to update");
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Void> deleteCategory(@PathVariable Long id)
	{
		try {
			svcCategory.deleteCategory(id);
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}

}
