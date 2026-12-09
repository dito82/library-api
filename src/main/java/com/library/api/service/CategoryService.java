
package com.library.api.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.library.api.dto.CategoryRequestDTO;
import com.library.api.entity.Category;
import com.library.api.repository.CategoryRepository;

@Service
public class CategoryService {

	private final CategoryRepository categoryRepository;

	public CategoryService(CategoryRepository categoryRepository) {
		this.categoryRepository = categoryRepository;
	}

	public List<Category> findAll() {
		return categoryRepository.findAll();
	}

	public Category insert(CategoryRequestDTO dto) {
		Category category = new Category();
		category.setName(dto.getName());

		return categoryRepository.save(category);
	}
}
