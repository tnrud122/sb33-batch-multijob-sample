package com.example.batch.jobs;

import com.example.batch.tasklet.LogTasklet;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.transaction.PlatformTransactionManager;

public final class JobFactory {

    private JobFactory() {}

    public static Step logStep(String stepName,
                               JobRepository jobRepository,
                               PlatformTransactionManager tx,
                               String taskletName,
                               String message) {
        return new StepBuilder(stepName, jobRepository)
                .tasklet(new LogTasklet(taskletName, message), tx)
                .build();
    }

    public static Job twoStepJob(String jobName,
                                 JobRepository jobRepository,
                                 Step step1,
                                 Step step2) {
        return new JobBuilder(jobName, jobRepository)
                .start(step1)
                .next(step2)
                .build();
    }
}
