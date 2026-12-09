
package com.library.api.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class BookCategoryRequestDTO {

	@NotNull(message = "Category ID is required")
	@Positive(message = "Category ID must be positive")
	private Long categoryId;

	public Long getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Long categoryId) {
		this.categoryId = categoryId;
	}
}
