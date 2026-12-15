package com.library.api.mapper;

import org.springframework.stereotype.Component;

import com.library.api.dto.BookRequestDTO;
import com.library.api.dto.BookResponseDTO;
import com.library.api.dto.CategoryResponseDTO;
import com.library.api.entity.Book;

@Component
public class BookMapper {

	public BookResponseDTO toDTO(Book book) {

		CategoryResponseDTO categoryDTO = null;

		if (book.getCategory() != null) {
			categoryDTO = new CategoryResponseDTO(book.getCategory().getId(), book.getCategory().getName());
		}

		return new BookResponseDTO(book.getId(), book.getTitle(), book.getAuthor(), book.getIsbn(),
				book.getPublicationYear(), book.getPrice(), book.getAvailable(), categoryDTO);
	}

	public Book toEntity(BookRequestDTO dto) {

		Book book = new Book();

		book.setTitle(dto.getTitle());
		book.setAuthor(dto.getAuthor());
		book.setIsbn(dto.getIsbn());
		book.setPublicationYear(dto.getPublicationYear());
		book.setPrice(dto.getPrice());
		book.setAvailable(dto.getAvailable());

		return book;
	}

	public void updateEntity(Book book, BookRequestDTO dto) {

		book.setTitle(dto.getTitle());
		book.setAuthor(dto.getAuthor());
		book.setIsbn(dto.getIsbn());
		book.setPublicationYear(dto.getPublicationYear());
		book.setPrice(dto.getPrice());
		book.setAvailable(dto.getAvailable());
	}
}