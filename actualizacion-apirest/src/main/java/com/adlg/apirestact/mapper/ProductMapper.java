package com.adlg.apirestact.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.adlg.apirestact.dto.ProductDTO;
import com.adlg.apirestact.entity.Product;

@Component
public class ProductMapper {
	
	@Autowired
	private ModelMapper modelMapper;
	
	public Product toEntity(ProductDTO productDTO)
	{
		return modelMapper.map(productDTO, Product.class);
	}
	
	public void toEntity(ProductDTO productDTO, Product existingProduct)
	{
		modelMapper.map(productDTO, existingProduct);
	}
	
	public ProductDTO toDto(Product product)
	{
		return modelMapper.map(product, ProductDTO.class);
	}
	
	public void toDto(Product product, ProductDTO existingProduct)
	{
		modelMapper.map(product, existingProduct);
	}
}
