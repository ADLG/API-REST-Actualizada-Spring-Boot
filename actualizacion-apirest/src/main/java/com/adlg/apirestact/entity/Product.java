package com.adlg.apirestact.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "name", nullable = false, length = 100)
	private String name;
	@Column(name = "description")
	private String description;
	@Column(name = "price", nullable = false)
	private Double price;
	@Column(name = "amount", nullable = false)
	private int amount;
	@Enumerated(EnumType.STRING)
	@Column(name = "state", nullable = false)
	private ProductState state;
	
	@ManyToOne
	@JoinColumn(name = "id_category",referencedColumnName = "id_category")
	private Category category;
}
