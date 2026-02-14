package com.example.starter;

import com.example.dto.TravelRequest;
import com.example.workflow.TravelWorkFlow;
import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowOptions;
import io.temporal.serviceclient.WorkflowServiceStubs;
import org.springframework.stereotype.Component;

@Component
public class TravelBookWorkFlowStarter {

    // Used to communicate with Temporal server
    private final WorkflowServiceStubs workflowServiceStubs;

    public TravelBookWorkFlowStarter(WorkflowServiceStubs workflowServiceStubs) {
        this.workflowServiceStubs = workflowServiceStubs;
    }

    /**
     * This method starts the Travel Workflow
     */
    public void startWorkFlow(TravelRequest request){

        // Create WorkflowClient to interact with Temporal
        WorkflowClient workflowClient =
                WorkflowClient.newInstance(workflowServiceStubs);

        // Create workflow stub (like a proxy to start workflow)
        TravelWorkFlow workflow =
                workflowClient.newWorkflowStub(
                        TravelWorkFlow.class,
                        WorkflowOptions.newBuilder()
                                .setTaskQueue("TRAVEL_TASK_QUEUE") // must match worker queue
                                .build()
                );

        // Start workflow execution
        workflow.bookTrip(request);
    }
}
