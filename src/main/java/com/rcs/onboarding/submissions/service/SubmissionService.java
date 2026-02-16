package com.rcs.onboarding.submissions.service;

import com.rcs.onboarding.common.SubmissionStatus;
import com.rcs.onboarding.common.Utils;
import com.rcs.onboarding.exception.ResourceNotFoundException;
import com.rcs.onboarding.forms.entity.FormTemplate;
import com.rcs.onboarding.forms.repository.FormTemplateRepository;
import com.rcs.onboarding.submissions.dto.SubmissionRequestDTO;
import com.rcs.onboarding.submissions.entity.StatusAudit;
import com.rcs.onboarding.submissions.entity.Submission;
import com.rcs.onboarding.submissions.events.FormApprovedEvent;
import com.rcs.onboarding.submissions.repository.StatusAuditRepository;
import com.rcs.onboarding.submissions.repository.SubmissionRepository;
import com.rcs.onboarding.validator.service.SchemaValidationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class SubmissionService {

    private final SubmissionRepository submissionRepo;
    private final StatusAuditRepository auditRepo;
    private final ApplicationEventPublisher eventPublisher;
    private final FormTemplateRepository templateRepo;
    private final SchemaValidationService schemaValidationService;

    @Transactional
    public Submission createSubmission(SubmissionRequestDTO dto) {
        FormTemplate template = templateRepo.findFirstByTypeAndActiveTrueOrderByVersionDesc(dto.getFormType())
                .orElseThrow(() -> new ResourceNotFoundException("No active template found"));

        schemaValidationService.validate(dto.getFormData(), template.getSchemaDefinition());

        String jsonPayload = Utils.serializeToJson(dto.getFormData());
        Submission submission = Submission.builder()
                .customerId(dto.getCustomerId())
                .formType(dto.getFormType())
                .template(template)
                .formData(jsonPayload)
                .status(SubmissionStatus.SUBMITTED)
                .build();

        return submissionRepo.save(submission);
    }

    @Transactional
    public void updateStatus(Long id, SubmissionStatus newStatus, String remarks, String user) {
        Submission submission = submissionRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Submission not found"));

        SubmissionStatus oldStatus = submission.getStatus();
        submission.setStatus(newStatus);
        submission.setReviewerRemarks(remarks);
        submissionRepo.save(submission);

        //auditing
        auditRepo.save(StatusAudit.builder()
                .submissionId(id)
                .fromStatus(oldStatus)
                .toStatus(newStatus)
                .remarks(remarks)
                .changedBy(user)
                .build());

        //notification Trigger
        if (newStatus == SubmissionStatus.APPROVED) {
            eventPublisher.publishEvent(new FormApprovedEvent(id, submission.getCustomerId(), submission.getFormType().name()));
        }
    }

    public List<Submission> getSubmissionsByStatus(SubmissionStatus status) {
        if (status == null) {
            return submissionRepo.findAll();
        }
        return submissionRepo.findByStatus(status);
    }

    public List<StatusAudit> getSubmissionHistory(Long submissionId) {
        if (!submissionRepo.existsById(submissionId)) {
            throw new ResourceNotFoundException("Submission not found with id: " + submissionId);
        }
        return auditRepo.findBySubmissionIdOrderByTimestampDesc(submissionId);
    }

}