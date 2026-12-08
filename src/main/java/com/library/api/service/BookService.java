package com.library.api.service;

import java.math.BigDecimal;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.library.api.dto.BookRequestDTO;
import com.library.api.entity.Book;
import com.library.api.repository.BookRepository;

/*Essa anotação informa ao Spring:
Esta classe representa um componente da camada de serviço da aplicação.
Quando a aplicação inicia, o Spring realiza o processo chamado Component Scan.
*/
@Service
public class BookService {

	private final BookRepository bookRepository;

	public BookService(BookRepository bookRepository) {
		this.bookRepository = bookRepository;
	}

	public Page<Book> findAll(Pageable pageable) {
		return bookRepository.findAll(pageable);
	}

	public Page<Book> search(String title, String author, Boolean available, BigDecimal minPrice, BigDecimal maxPrice,
			Pageable pageable) {

		return bookRepository.search(title, author, available, minPrice, maxPrice, pageable);
	}

	public Book findById(Long id) {
		return bookRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found."));
	}

	public Book insert(BookRequestDTO dto) {

		Book book = new Book();
		// Copiando os dados recebidos pelo DTO para a entidade.
		copyToEntity(book, dto);
		return bookRepository.save(book);
	}

	public Book update(Long id, BookRequestDTO dto) {

		Book book = findById(id);
		copyToEntity(book, dto);

		return bookRepository.save(book);
	}

	public void delete(Long id) {
		Book book = findById(id);
		bookRepository.delete(book);
	}

	private void copyToEntity(Book book, BookRequestDTO dto) {

		book.setTitle(dto.getTitle());
		book.setAuthor(dto.getAuthor());
		book.setIsbn(dto.getIsbn());
		book.setPublicationYear(dto.getPublicationYear());
		book.setPrice(dto.getPrice());
		book.setAvailable(dto.getAvailable());

	}

}