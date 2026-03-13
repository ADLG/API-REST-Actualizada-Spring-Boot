package com.adlg.apirestact.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.adlg.apirestact.dto.ProductDTO;
import com.adlg.apirestact.entity.Category;
import com.adlg.apirestact.entity.Product;
import com.adlg.apirestact.entity.ProductState;
import com.adlg.apirestact.exceptions.BadRequestException;
import com.adlg.apirestact.exceptions.ResourceNotFoundException;
import com.adlg.apirestact.mapper.ProductMapper;
import com.adlg.apirestact.repository.RepoCategory;
import com.adlg.apirestact.repository.RepoProduct;

@Service
public class SvcProductImp implements SvcProduct
{
	@Autowired
	private RepoProduct repoProduct;
	
	@Autowired
	private RepoCategory repoCategory;
	
	@Autowired 
	private ProductMapper productMapper;

	@Override
	public ProductDTO registerProduct(Long idCategory, ProductDTO productDto) {
		Category category = repoCategory.findById(idCategory)
				.orElseThrow(() -> new ResourceNotFoundException("Category "+idCategory+" not found"));
		
		if (productDto.getPrice() == null || productDto.getPrice() <= 0)
			throw new BadRequestException("Price must be greater than or equal to zero");
		
		Product product = productMapper.toEntity(productDto);
		productDto.setCategory(category);
		
		Product productSave = repoProduct.save(product);
		return productMapper.toDto(productSave);
	}

	@Override
	public List<ProductDTO> listProducts() {
		List<Product> products = repoProduct.findAll();
		return products.stream().map(productMapper::toDto).toList();
	}

	@Override
	public Optional<ProductDTO> searchByName(String name) {
		Optional<Product> product = repoProduct.findByName(name);
		return product.map(productMapper::toDto);
	}

	@Override
	public Optional<ProductDTO> searchById(Long id) {
		Optional<Product> product = repoProduct.findById(id);
		return product.map(productMapper::toDto);
	}

	@Override
	public ProductDTO updateProduct(Long id, ProductDTO productDto) {
		Product productUpdate = repoProduct.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Producto con ID " +id+ " no encontrado"));
		
		Category categoryFind = repoCategory.findById(productUpdate.getCategory().getId())
				.orElseThrow(() -> new ResourceNotFoundException("Category "+productUpdate.getCategory().getId()+" not found"));
		
		productUpdate.setName(productDto.getName());
		productUpdate.setDescription(productDto.getDescription());
		productUpdate.setPrice(productDto.getPrice());
		productUpdate.setAmount(productDto.getAmount());
		productUpdate.setState(productDto.getState());
		
		if(productDto.getCategory() != null && productDto.getCategory().getId() != null)
		{
			Category category = repoCategory.findById(productDto.getCategory().getId())
					.orElseThrow(() -> new ResourceNotFoundException("Category "+productDto.getCategory().getId()+" not found"));
			productUpdate.setCategory(category);
		}
		
		Product productoActualizado = repoProduct.save(productUpdate);
		return productMapper.toDto(productoActualizado);
	}

	@Override
	public void deleteProduct(Long id) {
		repoProduct.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Producto con ID " +id+ " no encontrado"));
		repoProduct.deleteById(id);
	}

	@Override
	public ProductDTO changeStateProduct(Long id, ProductState state) {
		Product productUpdate = repoProduct.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Producto con ID " +id+ " no encontrado"));
		
		Product productoActualizado = repoProduct.save(productUpdate);
		return productMapper.toDto(productoActualizado);
	}

	@Override
	public List<ProductDTO> getProductsByState(ProductState state) {
		List<Product> products = repoProduct.findByState(state);
		return products.stream().map(productMapper::toDto).toList();
	}

}
