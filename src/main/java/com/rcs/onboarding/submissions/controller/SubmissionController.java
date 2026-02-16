package com.rcs.onboarding.submissions.controller;

import com.rcs.onboarding.common.SubmissionStatus;
import com.rcs.onboarding.submissions.dto.SubmissionRequestDTO;
import com.rcs.onboarding.submissions.entity.StatusAudit;
import com.rcs.onboarding.submissions.entity.Submission;
import com.rcs.onboarding.submissions.service.SubmissionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/submissions")
@RequiredArgsConstructor
public class SubmissionController {

    private final SubmissionService submissionService;

    @PostMapping
    public ResponseEntity<Submission> submitForm(@Valid @RequestBody SubmissionRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(submissionService.createSubmission(request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Void> reviewSubmission(
            @PathVariable Long id,
            @RequestParam SubmissionStatus status,
            @RequestParam String remarks) {

        submissionService.updateStatus(id, status, remarks, "TPM_USER_01");
        return ResponseEntity.ok().build();
    }

    @GetMapping("/filter")
    public List<Submission> getSubmissions(@RequestParam(required = false) SubmissionStatus status) {
        return submissionService.getSubmissionsByStatus(status);
    }

    @GetMapping("/{id}/history")
    public List<StatusAudit> getHistory(@PathVariable Long id) {
        return submissionService.getSubmissionHistory(id);
    }
}