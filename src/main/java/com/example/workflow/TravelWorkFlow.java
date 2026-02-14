package com.example.workflow;

import com.example.dto.TravelRequest;
import io.temporal.workflow.WorkflowInterface;
import io.temporal.workflow.WorkflowMethod;

@WorkflowInterface
public interface TravelWorkFlow {
    @WorkflowMethod
    void bookTrip(TravelRequest request);
}
