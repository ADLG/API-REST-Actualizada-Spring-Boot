package com.adlg.apirestact.dto;

import com.adlg.apirestact.entity.Category;
import com.adlg.apirestact.entity.ProductState;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO
{
	private Long id;
	@NotBlank(message = "Product name cannot be blank")
	@Size(max = 100, message = "Product name cannot be more than 100 characters")
	private String name;
	@Size(max = 255, message = "Description cannot be more than 255 characters")
	private String description;
	@NotNull(message = "Price is required")
	@Min(value = 0,message = "Price must be greater than or equal to zero")
	private Double price;
	@NotNull(message = "Amount is required")
	@Min(value = 1,message = "Amount must be at least one")
	private int amount;
	@NotNull(message = "ProductState is required")
	private ProductState state;
	private Category category;
}
