package com.example.batch.jobs;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class Job5Config {

    public static final String JOB_NAME = "job5";

    @Bean(name = JOB_NAME)
    public Job job5(JobRepository jobRepository, PlatformTransactionManager tx) {
        Step step1 = JobFactory.logStep("job5_step1", jobRepository, tx, "job5_tasklet1", "Hello from step1");
        Step step2 = JobFactory.logStep("job5_step2", jobRepository, tx, "job5_tasklet2", "Hello from step2");
        return JobFactory.twoStepJob(JOB_NAME, jobRepository, step1, step2);
    }
}
