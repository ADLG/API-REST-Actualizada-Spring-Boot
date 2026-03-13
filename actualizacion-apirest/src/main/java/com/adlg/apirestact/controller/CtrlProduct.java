package com.adlg.apirestact.controller;

import java.util.List;
import java.util.Optional;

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

import com.adlg.apirestact.dto.ProductDTO;
import com.adlg.apirestact.entity.ProductState;
import com.adlg.apirestact.service.SvcProduct;

@RestController
@RequestMapping("/api/products")
public class CtrlProduct
{
	@Autowired
	private SvcProduct svcProduct;
	
	@PostMapping("/register/{idcategory}")
	public ResponseEntity<?> registerProduct(@PathVariable Long idcategory,@RequestBody ProductDTO productDto)
	{
		ProductDTO newProduct = svcProduct.registerProduct(idcategory,productDto);
		return ResponseEntity.status(HttpStatus.CREATED).body(newProduct);
	}
	
	@GetMapping
	public ResponseEntity<List<ProductDTO>> listProducts()
	{
		List<ProductDTO> products = svcProduct.listProducts();
		return ResponseEntity.ok(products);
	}
	
	@GetMapping("/search/name/{name}")
	public ResponseEntity<?> searchByName(@PathVariable String name)
	{
		Optional<ProductDTO> product = svcProduct.searchByName(name);
		return product.isPresent() ?
				ResponseEntity.ok(product.get())
				:
				ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found");
	}

	@GetMapping("/search/id/{id}")
	public ResponseEntity<?> searchByName(@PathVariable Long id)
	{
		Optional<ProductDTO> product = svcProduct.searchById(id);
		return product.isPresent() ?
				ResponseEntity.ok(product.get())
				:
				ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found");
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<?> updateProduct(@PathVariable Long id, @RequestBody ProductDTO product)
	{
		try
		{
			ProductDTO updatedProduct = new ProductDTO();
			updatedProduct.setId(id);			
			updatedProduct.setName(product.getName());
			updatedProduct.setDescription(product.getDescription());
			updatedProduct.setPrice(product.getPrice());
			updatedProduct.setAmount(product.getAmount());
			updatedProduct.setState(product.getState());
			updatedProduct.setCategory(product.getCategory());
			
			ProductDTO dbProduct = svcProduct.updateProduct(id, updatedProduct);
			return ResponseEntity.ok(dbProduct);
		}catch (Exception e) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		}
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteProduct(@PathVariable Long id)
	{
		try {
			svcProduct.deleteProduct(id);
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		}
	}
	
	@PutMapping("/state/{id}")
	public ResponseEntity<?> changeStateProduct(@PathVariable Long id, @RequestBody ProductState state)
	{
		try {
			ProductDTO updatedProduct = svcProduct.changeStateProduct(id, state);
			return ResponseEntity.ok(updatedProduct);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		}
	}
	
	@GetMapping("/state/{state}")
	public ResponseEntity<List<ProductDTO>> listProductsByState(@PathVariable ProductState state)
	{
		return ResponseEntity.ok(svcProduct.getProductsByState(state));
	}
}
