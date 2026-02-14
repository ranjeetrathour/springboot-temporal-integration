package com.example.activity.impl;

import com.example.activity.TravelActivity;
import com.example.dto.TravelRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * this class is an service which call to other service
 */
@Service
@Slf4j
public class TravelActivityImpl implements TravelActivity {

    @Override
    public void bookFlight(TravelRequest request) {
        log.info("Starting flight booking for userId={}, destination={}, date={}",
                request.getUserId(),
                request.getDestination(),
                request.getTravelDate());

        // Here we can call flight microservice using REST/gRPC
        log.info("Flight booking service call completed successfully");
    }

    @Override
    public void bookHotel(TravelRequest request) {
        log.info("Starting hotel booking for userId={}, destination={}, date={}",
                request.getUserId(),
                request.getDestination(),
                request.getTravelDate());

        // Call hotel microservice here
        log.info("Hotel booking service call completed successfully");
    }

    @Override
    public void bookCab(TravelRequest request) {
        log.info("Starting cab booking for userId={}, destination={}, date={}",
                request.getUserId(),
                request.getDestination(),
                request.getTravelDate());

        // Call cab microservice here
        log.info("Cab booking service call completed successfully");
    }
}
