package com.rcs.onboarding.submissions.events;

import lombok.Value;

@Value
public class FormApprovedEvent {
    Long submissionId;
    String customerId;
    String formType;
}
