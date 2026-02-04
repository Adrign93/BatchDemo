package com.adrign93.BatchDemo.writer;

import com.adrign93.BatchDemo.domain.entity.BookSold;
import com.adrign93.BatchDemo.repository.BookSoldRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;

/**
 * Writer de libros
 */
@Slf4j
@Component
public class BookSoldItemWriter implements ItemWriter<BookSold> {

    /**
     * Repositorio de libros
     */
    private final BookSoldRepository repository;

    /**
     * Contructor
     */
    public BookSoldItemWriter(BookSoldRepository repository) {
        this.repository = repository;
    }

    /**
     * Escribe en la base de datos los libros
     * @param chunk Chunk de libros
     */
    @Override
    public void write(Chunk<? extends BookSold> chunk) {
        chunk.getItems().forEach((book) -> log.debug("libro: {}", book));
        repository.saveAll(chunk.getItems());
    }
}
