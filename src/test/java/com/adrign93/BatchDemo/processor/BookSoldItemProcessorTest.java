package com.adrign93.BatchDemo.processor;


import com.adrign93.BatchDemo.domain.dto.BookSoldDTO;
import com.adrign93.BatchDemo.domain.entity.BookSold;
import com.adrign93.BatchDemo.enums.Category;
import com.adrign93.BatchDemo.util.FunctionsUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.StepExecution;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BookSoldItemProcessorTest {

    @InjectMocks
    private BookSoldItemProcessor bookSoldItemProcessor;


    @Test
    void test_beforeStep_withValidTaxesPer_setsTaxesPerField() {
        // Arrange
        StepExecution stepExecution = Mockito.mock(StepExecution.class);
        JobExecution jobExecution = Mockito.mock(JobExecution.class);
        JobParameters jobParameters = Mockito.mock(JobParameters.class);

        when(stepExecution.getJobExecution()).thenReturn(jobExecution);
        when(jobExecution.getJobParameters()).thenReturn(jobParameters);
        when(jobParameters.getDouble("taxesPer", 0.0)).thenReturn(15.0);

        // Act
        bookSoldItemProcessor.beforeStep(stepExecution);

        // Assert
        Double result = (Double) ReflectionTestUtils.getField(bookSoldItemProcessor, "taxesPer");
        assertEquals(15.0, result);
    }

    @Test
    void test_beforeStep_withNoTaxesPer_setsTaxesPerFieldToDefault() {
        // Arrange
        StepExecution stepExecution = Mockito.mock(StepExecution.class);
        JobExecution jobExecution = Mockito.mock(JobExecution.class);
        JobParameters jobParameters = Mockito.mock(JobParameters.class);

        when(stepExecution.getJobExecution()).thenReturn(jobExecution);
        when(jobExecution.getJobParameters()).thenReturn(jobParameters);
        when(jobParameters.getDouble("taxesPer", 0.0)).thenReturn(0.0);

        // Act
        bookSoldItemProcessor.beforeStep(stepExecution);

        // Assert
        Double result = (Double) ReflectionTestUtils.getField(bookSoldItemProcessor, "taxesPer");
        assertEquals(0.0, result); // Field should default to 0.0
    }

    @Test
    void test_process_withValidInput_returnsExpectedBookSold() {
        // Arrange
        BookSoldDTO bookSoldDTO = BookSoldDTO.builder()
                .name("Book Name")
                .category(Category.SCIFI)
                .price(100.0)
                .date("2022-01-01")
                .build();
        ReflectionTestUtils.setField(bookSoldItemProcessor, "taxesPer", 0.1);

        // Act
        BookSold processedBook = bookSoldItemProcessor.process(bookSoldDTO);

        // Assert
        assertNotNull(processedBook);
        assertEquals(bookSoldDTO.getName(), processedBook.getName());
        assertEquals(bookSoldDTO.getCategory().name(), processedBook.getCategory());
        assertEquals(bookSoldDTO.getPrice(), processedBook.getPrice());
        assertEquals(FunctionsUtils.calculateNetIncome.apply(bookSoldDTO.getPrice(), 0.1), processedBook.getNetPrice());
        assertEquals(FunctionsUtils.formatDate.apply(bookSoldDTO.getDate()), processedBook.getDate());
    }

    @Test
    void test_process_withNullInput_returnNull() {
        // Nos aseguramos que devuelve null
        BookSold result = bookSoldItemProcessor.process(null);
        assertNull(result);
    }
}