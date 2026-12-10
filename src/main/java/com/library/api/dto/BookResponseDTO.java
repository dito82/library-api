
package com.library.api.dto;

import java.math.BigDecimal;

public record BookResponseDTO(Long id, String title, String author, String isbn, Integer publicationYear,
		BigDecimal price, Boolean available, CategoryResponseDTO category) {
}
