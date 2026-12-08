package com.library.api.repository;

import java.math.BigDecimal;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.library.api.entity.Book;

public interface BookRepository extends JpaRepository<Book, Long> {

	@Query("""
			SELECT b FROM Book b
			WHERE (CAST(:title AS string) IS NULL OR
			       LOWER(b.title) LIKE
			       LOWER(CONCAT('%', CAST(:title AS string), '%')))
			AND (CAST(:author AS string) IS NULL OR
			     LOWER(b.author) LIKE
			     LOWER(CONCAT('%', CAST(:author AS string), '%')))
			AND (:available IS NULL OR b.available = :available)
			AND (:minPrice IS NULL OR b.price >= :minPrice)
			AND (:maxPrice IS NULL OR b.price <= :maxPrice)
			""")
	Page<Book> search(@Param("title") String title, @Param("author") String author,
			@Param("available") Boolean available, @Param("minPrice") BigDecimal minPrice,
			@Param("maxPrice") BigDecimal maxPrice, Pageable pageable);

}

/*
 * Herdando funcionalidades de JpaRepository. Sem escrever nenhuma
 * implementação, nosso Repository já possui: save(book); findById(id);
 * findAll(); deleteById(id); existsById(id); count();
 */