package com.example.jobrunr;

import org.jobrunr.scheduling.JobRequestScheduler;
import org.jobrunr.scheduling.carbonaware.CarbonAware;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@SpringBootApplication
public class JobrunrApplication {

    public static void main(String[] args) {
        SpringApplication.run(JobrunrApplication.class, args);
    }

    @Bean
    ApplicationRunner runner(JobRequestScheduler scheduler) {
        return _ -> {
            var jobRequest = new MyJobRequest("World!");
            var future = Instant.now().plus(2, ChronoUnit.SECONDS);
            scheduler.schedule(future, jobRequest);
            scheduler.scheduleRecurrently("id-1",
                    CarbonAware.dailyBetween(12, 13), jobRequest);

        };
    }
}

