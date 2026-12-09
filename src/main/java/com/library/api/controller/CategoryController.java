
package com.library.api.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.library.api.dto.CategoryRequestDTO;
import com.library.api.entity.Category;
import com.library.api.service.CategoryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

	private final CategoryService categoryService;

	public CategoryController(CategoryService categoryService) {
		this.categoryService = categoryService;
	}

	@GetMapping
	public List<Category> findAll() {
		return categoryService.findAll();
	}

	@PostMapping
	public ResponseEntity<Category> insert(@Valid @RequestBody CategoryRequestDTO dto) {

		Category category = categoryService.insert(dto);

		return ResponseEntity.status(HttpStatus.CREATED).body(category);
	}
}
