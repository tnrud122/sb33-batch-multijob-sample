# Spring Boot 3.3.x + Spring Batch multi-job sample (Java 17)

- 5 jobs in one application (job1..job5)
- each job has 2 tasklet steps
- only ONE job runs on application start, selected by application.yml
- required job parameter: regdate

## Config
application.yml:
- spring.batch.job.enabled=false (disable Boot auto runner)
- app.run.job-name: job1
- app.run.regdate: 20260203

## Run
Default (application.yml):
```bash
./gradlew bootRun
```

Override:
```bash
./gradlew bootRun --args="--jobName=job3 --regdate=20260201"
```
