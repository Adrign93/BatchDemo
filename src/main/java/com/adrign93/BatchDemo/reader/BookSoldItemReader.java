package com.adrign93.BatchDemo.reader;

import com.adrign93.BatchDemo.domain.dto.BookSoldDTO;


import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

/**
 * Reader de libros
 */
@Component
public class BookSoldItemReader extends FlatFileItemReader<BookSoldDTO> {

    /**
     * En el constructor del reader definimos el maper y el tokenizer
     */
    public BookSoldItemReader() {

        // Configuración de la instancia actual
        this.setName("bookSoldItemReader");
        // Obtenemos el csv a leer
        this.setResource(new ClassPathResource("books.csv"));

        // Definimos el mapper
        DefaultLineMapper<BookSoldDTO> lineMapper = new DefaultLineMapper<>();
        // Definimos el tokenizer con el valor de las cabeceras del csv y su delimitador
        DelimitedLineTokenizer tokenizer = new DelimitedLineTokenizer();
        tokenizer.setNames("name", "category", "price", "date");
        tokenizer.setDelimiter(";");

        BeanWrapperFieldSetMapper<BookSoldDTO> fieldSetMapper = new BeanWrapperFieldSetMapper<>();
        fieldSetMapper.setTargetType(BookSoldDTO.class);

        lineMapper.setLineTokenizer(tokenizer);
        lineMapper.setFieldSetMapper(fieldSetMapper);

        this.setLineMapper(lineMapper);
    }
}