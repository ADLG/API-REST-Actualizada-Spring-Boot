package com.adlg.apirestact.service;

import java.util.List;
import java.util.Optional;

import com.adlg.apirestact.dto.ProductDTO;
import com.adlg.apirestact.entity.ProductState;

public interface SvcProduct
{
	ProductDTO registerProduct(Long idCategory, ProductDTO productDto);
	List<ProductDTO> listProducts();
	Optional<ProductDTO> searchByName(String name);
	Optional<ProductDTO> searchById(Long id);
	ProductDTO updateProduct(Long id, ProductDTO productDto);
	void deleteProduct(Long id);
	ProductDTO changeStateProduct(Long id, ProductState state);
	List<ProductDTO> getProductsByState(ProductState state);
}
