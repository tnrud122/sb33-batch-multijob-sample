package com.example.batch.runner;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.configuration.JobRegistry;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class SingleJobRunner implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(SingleJobRunner.class);

    private final JobLauncher jobLauncher;
    private final JobRegistry jobRegistry;

    @Value("${app.run.job-name:}")
    private String configuredJobName;

    @Value("${app.run.regdate:}")
    private String configuredRegdate;

    public SingleJobRunner(JobLauncher jobLauncher, JobRegistry jobRegistry) {
        this.jobLauncher = jobLauncher;
        this.jobRegistry = jobRegistry;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        String jobName = args.containsOption("jobName") ? args.getOptionValues("jobName").get(0) : configuredJobName;
        String regdate = args.containsOption("regdate") ? args.getOptionValues("regdate").get(0) : configuredRegdate;

        if (jobName == null || jobName.isBlank()) {
            throw new IllegalArgumentException("Job name is required. Set app.run.job-name or pass --jobName=...");
        }
        if (regdate == null || regdate.isBlank()) {
            throw new IllegalArgumentException("regdate is required. Set app.run.regdate or pass --regdate=YYYYMMDD");
        }

        Job job = jobRegistry.getJob(jobName);

        JobParameters params = new JobParametersBuilder()
                .addString("regdate", regdate)
                .addString("runAt", LocalDateTime.now().toString())
                .toJobParameters();

        log.info("Launching jobName={} params={}", jobName, params);

        JobExecution exec = jobLauncher.run(job, params);
        log.info("Job finished. status={} exit={}", exec.getStatus(), exec.getExitStatus());
    }
}
