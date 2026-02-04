package com.adrign93.BatchDemo.task;


import com.adrign93.BatchDemo.repository.ParamsRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.item.ExecutionContext;
import org.springframework.batch.repeat.RepeatStatus;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ChargeParamsFromDBTaskletTest {

    @Mock
    private ParamsRepository paramsRepository;

    @InjectMocks
    private ChargeParamsFromDBTasklet chargeParamsFromDBTasklet;

    @Test
    void test_execute_WithParams_Ok() throws Exception {
        StepContribution contribution = Mockito.mock(StepContribution.class);
        ChunkContext chunkContext = Mockito.mock(ChunkContext.class);
        StepExecution stepExecution = Mockito.mock(StepExecution.class);
        JobExecution jobExecution = Mockito.mock(JobExecution.class);
        ExecutionContext executionContext = Mockito.mock(ExecutionContext.class);

        when(contribution.getStepExecution()).thenReturn(stepExecution);
        when(stepExecution.getJobExecution()).thenReturn(jobExecution);
        when(jobExecution.getExecutionContext()).thenReturn(executionContext);

        RepeatStatus result = chargeParamsFromDBTasklet.execute(contribution, chunkContext);
        assertNotNull(result);
        assertEquals( RepeatStatus.FINISHED, result);
    }
}