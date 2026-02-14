package com.example.activity;

import com.example.dto.TravelRequest;
import io.temporal.activity.ActivityInterface;

@ActivityInterface
public interface TravelActivity {
    void bookFlight(TravelRequest request);
    void bookHotel(TravelRequest request);
    void bookCab(TravelRequest request);
}
