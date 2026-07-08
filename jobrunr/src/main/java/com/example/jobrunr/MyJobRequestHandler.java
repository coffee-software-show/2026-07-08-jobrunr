package com.example.jobrunr;

import org.jobrunr.jobs.lambdas.JobRequestHandler;
import org.springframework.stereotype.Component;

@Component
public class MyJobRequestHandler implements JobRequestHandler<MyJobRequest> {

    @Override
    public void run(MyJobRequest jobRequest) throws Exception {
        IO.println("Hello " + jobRequest.name() + "!");
    }
}
