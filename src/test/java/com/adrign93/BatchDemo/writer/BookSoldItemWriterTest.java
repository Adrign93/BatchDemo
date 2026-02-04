package com.adrign93.BatchDemo.writer;


import com.adrign93.BatchDemo.domain.entity.BookSold;
import com.adrign93.BatchDemo.repository.BookSoldRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.batch.item.Chunk;

import java.util.List;

import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class BookSoldItemWriterTest {

    @InjectMocks
    BookSoldItemWriter bookSoldItemWriter;

    @Mock
    private BookSoldRepository repository;

    @Test
    void test_writer_listOfBooks_OK(){
        // Creamos el chunk para pasarlo por parametro
        BookSold bookSold = BookSold.builder().build();
        Chunk<BookSold> chunk = new Chunk<>(List.of(bookSold));

        // Llamaos a write
        bookSoldItemWriter.write(chunk);

        // Validamos que solo se ejecuta el saveAll una vez
        verify(repository, times(1)).saveAll(anyList());
    }


}