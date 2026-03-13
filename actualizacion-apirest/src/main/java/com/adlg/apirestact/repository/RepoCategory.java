package com.adlg.apirestact.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.adlg.apirestact.entity.Category;

@Repository
public interface RepoCategory extends JpaRepository<Category, Long>
{
	Optional<Category> findByName(String name);
	boolean existsByName(String name);
}
