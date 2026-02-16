package com.rcs.onboarding.notifications.internal;

import com.rcs.onboarding.submissions.events.FormApprovedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class DependentTeamListener {

    @Async
    @EventListener
    public void handleApproval(FormApprovedEvent event) {
        log.info("RCS Form Approved! Starting technical onboarding for Customer: {}", event.getCustomerId());

        // 1. Send Email to Technical Operations
        //or
        // send notification on some channel
        // or
        //call future downstream services

        log.info("Dependent teams notified for Submission ID: {}", event.getSubmissionId());
    }
}
