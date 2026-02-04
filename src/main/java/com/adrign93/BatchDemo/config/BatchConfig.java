package com.adrign93.BatchDemo.config;

import com.adrign93.BatchDemo.domain.dto.BookSoldDTO;
import com.adrign93.BatchDemo.domain.entity.BookSold;
import com.adrign93.BatchDemo.processor.BookSoldItemProcessor;
import com.adrign93.BatchDemo.reader.BookSoldItemReader;
import com.adrign93.BatchDemo.task.ChargeParamsFromDBTasklet;
import com.adrign93.BatchDemo.writer.BookSoldItemWriter;


import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;

import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

/**
 * Configuración de batch
 */
@Configuration
public class BatchConfig {

    @Bean
    public Job importBooksJob(JobRepository jobRepository, Step chargeParamsStep, Step stepBooks ) {
        return new JobBuilder("importBooksJob", jobRepository)
                .start(chargeParamsStep)
                .next(stepBooks)
                .build();
    }

    @Bean
    public Step chargeParamsStep(JobRepository jobRepository,
                                 ChargeParamsFromDBTasklet chargeParamsFromDBTasklet,
                                 PlatformTransactionManager transactionManager) {
        return new StepBuilder("chargeParamsStep", jobRepository)
                .tasklet(chargeParamsFromDBTasklet, transactionManager)
                .build();
    }

    /**
     * Definimos el bean del item writer
     * @param jobRepository JobRepository
     * @param transactionManager PlatformTransactionManager
     * @param bookSoldItemWriter BookSoldItemWriter
     * @return Step
     */
    @Bean
    public Step stepBooks(JobRepository jobRepository,
                          PlatformTransactionManager transactionManager,
                          BookSoldItemReader bookSoldItemReader,
                          BookSoldItemProcessor bookSoldItemProcessor,
                          BookSoldItemWriter bookSoldItemWriter) {
        return new StepBuilder("stepBooks", jobRepository)
                .<BookSoldDTO, BookSold>chunk(100, transactionManager)
                .reader(bookSoldItemReader)
                .processor(bookSoldItemProcessor)
                .writer(bookSoldItemWriter)
                .build();
    }
}
