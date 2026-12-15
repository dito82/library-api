package com.library.api.controller;

import java.math.BigDecimal;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.library.api.dto.BookCategoryRequestDTO;
import com.library.api.dto.BookRequestDTO;
import com.library.api.dto.BookResponseDTO;
import com.library.api.service.BookService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/books")
public class BookController {

	private final BookService bookService;

	public BookController(BookService bookService) {
		this.bookService = bookService;
	}

	@GetMapping
	public Page<BookResponseDTO> findAll(Pageable pageable) {
		return bookService.findAll(pageable);
	}

	@GetMapping("/search")
	public Page<BookResponseDTO> search(@RequestParam(required = false) String title,
			@RequestParam(required = false) String author, @RequestParam(required = false) Boolean available,
			@RequestParam(required = false) BigDecimal minPrice, @RequestParam(required = false) BigDecimal maxPrice,
			@PageableDefault(size = 10, sort = "title") Pageable pageable) {

		return bookService.search(title, author, available, minPrice, maxPrice, pageable);
	}

	@GetMapping("/{id}")
	public BookResponseDTO findById(@PathVariable Long id) {
		return bookService.findById(id);
	}

	// O @Valid solicita que o Spring valide os campos do DTO antes de executar o
	// método.
	@PostMapping
	public ResponseEntity<BookResponseDTO> insert(@Valid @RequestBody BookRequestDTO dto) {
		BookResponseDTO response = bookService.insert(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@PutMapping("/{id}")
	public ResponseEntity<BookResponseDTO> update(@PathVariable Long id, @Valid @RequestBody BookRequestDTO dto) {

		BookResponseDTO response = bookService.update(id, dto);
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		bookService.delete(id);
		return ResponseEntity.noContent().build();
	}
	
	@PatchMapping("/{id}/category")
	public ResponseEntity<BookResponseDTO> assignCategory(@PathVariable Long id,
			@Valid @RequestBody BookCategoryRequestDTO dto) {

		BookResponseDTO response = bookService.assignCategory(id, dto.getCategoryId());

		return ResponseEntity.ok(response);
	}

}