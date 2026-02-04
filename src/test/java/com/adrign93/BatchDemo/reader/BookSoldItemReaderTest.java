package com.adrign93.BatchDemo.reader;


import com.adrign93.BatchDemo.domain.dto.BookSoldDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.batch.item.ExecutionContext;
import org.springframework.core.io.ByteArrayResource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class BookSoldItemReaderTest {

    private BookSoldItemReader reader;

    @BeforeEach
    void setUp() {
        reader = new BookSoldItemReader();
    }

    @Test
    void testReadCorrectly() throws Exception {
        // Preparamos los valores como si fueran los del csv en memoria
        String csvContent = "Star wars;SCIFI;35.50;2023-10-01\n" +
                "The Hobbit;FANTASY;20.00;2023-10-02";

        // Sobrescribimos el recurso para no depender del archivo físico en el test
        reader.setResource(new ByteArrayResource(csvContent.getBytes()));

        // Abrimos el reader
        reader.open(new ExecutionContext());

        // Verificamos el primer registro
        BookSoldDTO firstBook = reader.read();
        assertNotNull(firstBook);
        assertEquals("Star wars", firstBook.getName());
        assertNotNull(firstBook.getCategory());
        assertEquals("SCIFI", firstBook.getCategory().name());
        assertEquals(35.50, firstBook.getPrice());

        // Verificamos el segundo registro
        BookSoldDTO secondBook = reader.read();
        assertNotNull(secondBook);
        assertEquals("The Hobbit", secondBook.getName());

        // El tercer read() debe ser null (fin del archivo)
        assertNull(reader.read());

        reader.close();
    }

}