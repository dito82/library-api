package com.library.api.service;

import java.math.BigDecimal;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.library.api.dto.BookRequestDTO;
import com.library.api.dto.BookResponseDTO;
import com.library.api.entity.Book;
import com.library.api.entity.Category;
import com.library.api.mapper.BookMapper;
import com.library.api.repository.BookRepository;
import com.library.api.repository.CategoryRepository;

/*Essa anotação informa ao Spring:
Esta classe representa um componente da camada de serviço da aplicação.
Quando a aplicação inicia, o Spring realiza o processo chamado Component Scan.
*/
@Service
public class BookService {

	private final BookRepository bookRepository;
	private final CategoryRepository categoryRepository;
	private final BookMapper bookMapper;

	public BookService(BookRepository bookRepository, CategoryRepository categoryRepository, BookMapper bookMapper) {

		this.bookRepository = bookRepository;
		this.categoryRepository = categoryRepository;
		this.bookMapper = bookMapper;
	}

	@Transactional(readOnly = true)
	public Page<BookResponseDTO> findAll(Pageable pageable) {
		return bookRepository.findAll(pageable).map(bookMapper::toDTO);
	}

	@Transactional(readOnly = true)
	public Page<BookResponseDTO> search(String title, String author, Boolean available, BigDecimal minPrice,
			BigDecimal maxPrice, Pageable pageable) {

		return bookRepository.search(title, author, available, minPrice, maxPrice, pageable).map(bookMapper::toDTO);
	}

	@Transactional(readOnly = true)
	public BookResponseDTO findById(Long id) {
		return bookMapper.toDTO(findEntityById(id));
	}

	@Transactional
	public BookResponseDTO insert(BookRequestDTO dto) {

		Book book = bookMapper.toEntity(dto);
		// Copiando os dados recebidos pelo DTO para a entidade.
		Book saveBook = bookRepository.save(book);

		return bookMapper.toDTO(saveBook);
	}

	@Transactional
	public BookResponseDTO update(Long id, BookRequestDTO dto) {

		Book book = findEntityById(id);
		bookMapper.updateEntity(book, dto);
		Book updateBook = bookRepository.save(book);

		return bookMapper.toDTO(updateBook);
	}

	@Transactional
	public void delete(Long id) {
		Book book = findEntityById(id);
		bookRepository.delete(book);
	}

	@Transactional
	public BookResponseDTO assignCategory(Long bookId, Long categoryId) {
		Book book = findEntityById(bookId);

		Category category = categoryRepository.findById(categoryId)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found."));

		book.setCategory(category);

		Book savedBook = bookRepository.save(book);

		return bookMapper.toDTO(savedBook);
	}

	private Book findEntityById(Long id) {
		return bookRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found."));
	}

}