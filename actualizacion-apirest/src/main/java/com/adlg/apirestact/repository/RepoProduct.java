package com.adlg.apirestact.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.adlg.apirestact.entity.Product;
import com.adlg.apirestact.entity.ProductState;

@Repository
public interface RepoProduct extends JpaRepository<Product, Long>
{
	Optional<Product> findByName(String name);
	Optional<Product> findById(Long id);
	List<Product> findByState(ProductState state);
}
