package com.adrign93.BatchDemo.processor;

import com.adrign93.BatchDemo.domain.entity.BookSold;
import com.adrign93.BatchDemo.domain.dto.BookSoldDTO;
import com.adrign93.BatchDemo.util.FunctionsUtils;
import lombok.extern.slf4j.Slf4j;

import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.annotation.BeforeStep;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

/**
 * Processor de libros
 */
@Slf4j
@Component
public class BookSoldItemProcessor implements ItemProcessor<BookSoldDTO, BookSold> {

    private Double taxesPer;

    /**
     * Antes de ejecutar el paso ejecutamos este metodo
     * @param stepExecution StepExecution
     */
    @BeforeStep
    public void beforeStep(StepExecution stepExecution){
        // Cargamos del contexto el valor de taxPer
        this.taxesPer = stepExecution.getJobExecution().getJobParameters().getDouble("taxesPer", 0.0);

    }

    /**
     * Procesamos cada item calculando el valor sin impuestos y formateando la fecha
     * @param item BookSoldDTO
     * @return BookSold
     */
    @Override
    public BookSold process(BookSoldDTO item) {
        if(item == null) {
            return null;
        }
        return BookSold.builder()
                .name(item.getName())
                .category(item.getCategory().name())
                .price(item.getPrice())
                .netPrice(FunctionsUtils.calculateNetIncome.apply(item.getPrice(), taxesPer))
                .date(FunctionsUtils.formatDate.apply(item.getDate()))
                .build();
    }
}
