package com.example.batch.jobs;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class Job4Config {

    public static final String JOB_NAME = "job4";

    @Bean(name = JOB_NAME)
    public Job job4(JobRepository jobRepository, PlatformTransactionManager tx) {
        Step step1 = JobFactory.logStep("job4_step1", jobRepository, tx, "job4_tasklet1", "Hello from step1");
        Step step2 = JobFactory.logStep("job4_step2", jobRepository, tx, "job4_tasklet2", "Hello from step2");
        return JobFactory.twoStepJob(JOB_NAME, jobRepository, step1, step2);
    }
}
