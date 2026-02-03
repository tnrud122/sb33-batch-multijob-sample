package com.example.batch.tasklet;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;

public class LogTasklet implements Tasklet {

    private static final Logger log = LoggerFactory.getLogger(LogTasklet.class);

    private final String taskletName;
    private final String message;

    public LogTasklet(String taskletName, String message) {
        this.taskletName = taskletName;
        this.message = message;
    }

    @Override
    public RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) {
        String regdate = (String) chunkContext.getStepContext().getJobParameters().get("regdate");
        log.info("[{}] regdate={} | {}", taskletName, regdate, message);
        return RepeatStatus.FINISHED;
    }
}
