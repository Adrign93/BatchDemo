package com.adrign93.BatchDemo.task;


import com.adrign93.BatchDemo.domain.entity.BatchParams;
import com.adrign93.BatchDemo.repository.ParamsRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Cargamos los parametros desde la base de datos
 */
@Slf4j
@Component
public class ChargeParamsFromDBTasklet implements Tasklet {


    private final ParamsRepository paramsRepository;

    public ChargeParamsFromDBTasklet(@Autowired ParamsRepository paramsRepository){
        this.paramsRepository = paramsRepository;
    }

    /**
     * Metodo execute encargado de ejecutar la tasklet
     * @param contribution StepContribution
     * @param chunkContext ChunkContext
     * @return RepeatStatus
     * @throws Exception Exception
     */
    @Override
    public RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) throws Exception {

        //Obtenemos los valores de la base dedatos, en caso de no encontrar un valor asignamos el 15% por defecto
        Double taxesPer = 15.0;
        Optional<BatchParams> params = paramsRepository.findById(1L);
        if(params.isPresent()) {
            taxesPer = params.get().getValueParam();
            log.info("Valor encontrado en la base de datos {}", taxesPer);
        }

        // Añadimos los impuestos a la ejecución
        contribution.getStepExecution().getJobExecution().getExecutionContext().put("taxesPer", taxesPer);
        return RepeatStatus.FINISHED;
    }
}
