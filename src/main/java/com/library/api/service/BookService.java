package com.library.api.service;

import java.util.List;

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

	public List<Book> findAll() {
		return bookRepository.findAll();
	}

	public Book findById(Long id) {
		return bookRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found."));
	}

	public Book insert(BookRequestDTO dto) {

		Book book = new Book();

		// Copiando os dados recebidos pelo DTO para a entidade.
		book.setTitle(dto.getTitle());
		book.setAuthor(dto.getAuthor());
		book.setIsbn(dto.getIsbn());
		book.setPublicationYear(dto.getPublicationYear());
		book.setPrice(dto.getPrice());
		book.setAvailable(dto.getAvailable());

		return bookRepository.save(book);
	}

	public Book update(Long id, BookRequestDTO dto) {

		Book book = findById(id);
		book.setTitle(dto.getTitle());
		book.setAuthor(dto.getAuthor());
		book.setIsbn(dto.getIsbn());
		book.setPublicationYear(dto.getPublicationYear());
		book.setPrice(dto.getPrice());
		book.setAvailable(dto.getAvailable());

		return bookRepository.save(book);
	}

}