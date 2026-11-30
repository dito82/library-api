package com.library.api.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class BookRequestDTO {

	@NotBlank(message = "Title is required")
	@Size(max = 150, message = "Title must have at most 150 characters")
	private String title;

	@NotBlank(message = "Author is required")
	@Size(max = 120, message = "Author must have at most 120 characters")
	private String author;

	@NotBlank(message = "ISBN is required")
	@Size(max = 20, message = "ISBN must have at most 20 characters")
	private String isbn;

	@NotNull(message = "Publication year is required")
	@Min(value = 1, message = "Publication year must be positive")
	private Integer publicationYear;

	@NotNull(message = "Price is required")
	@DecimalMin(value = "0.01", message = "Price must be greater than zero")
	private BigDecimal price;

	@NotNull(message = "Availability is required")
	private Boolean available;

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public String getIsbn() {
		return isbn;
	}

	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}

	public Integer getPublicationYear() {
		return publicationYear;
	}

	public void setPublicationYear(Integer publicationYear) {
		this.publicationYear = publicationYear;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public Boolean getAvailable() {
		return available;
	}

	public void setAvailable(Boolean available) {
		this.available = available;
	}
}