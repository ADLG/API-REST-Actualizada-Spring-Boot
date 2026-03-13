package com.adlg.apirestact.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryDTO {

	private Long id;
	@NotBlank(message = "Caregory name required")
	@Size(min = 3, max = 50, message = "Caregory name must have between 3 and 50 characters")
	private String name;
}
