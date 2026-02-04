package com.adrign93.BatchDemo.repository;

import com.adrign93.BatchDemo.domain.entity.BookSold;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio de libros
 */
@Repository
public interface BookSoldRepository extends JpaRepository<BookSold, Long> {
}
