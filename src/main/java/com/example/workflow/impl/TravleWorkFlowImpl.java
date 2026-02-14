package com.example.workflow.impl;

import com.example.activity.TravelActivity;
import com.example.dto.TravelRequest;
import com.example.workflow.TravelWorkFlow;
import io.temporal.activity.ActivityOptions;
import io.temporal.workflow.Workflow;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.Duration;

@Slf4j
@Component
public class TravleWorkFlowImpl implements TravelWorkFlow {

    @Override
    public void bookTrip(TravelRequest request) {

        log.info("Starting Travel Workflow for userId={}", request.getUserId());

        // Simple Activity configuration (20 sec timeout)
        TravelActivity travelActivity =
                Workflow.newActivityStub(
                        TravelActivity.class,
                        ActivityOptions.newBuilder()
                                .setStartToCloseTimeout(Duration.ofSeconds(20))
                                .build()
                );

        // Sequential execution
        travelActivity.bookFlight(request);
        travelActivity.bookHotel(request);
        travelActivity.bookCab(request);

        log.info("Travel booking completed successfully for userId={}",
                request.getUserId());
    }
}
