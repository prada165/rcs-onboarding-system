package com.rcs.onboarding.submissions.repository;

import com.rcs.onboarding.common.FormType;
import com.rcs.onboarding.forms.entity.FormTemplate;
import com.rcs.onboarding.submissions.entity.StatusAudit;
import com.rcs.onboarding.submissions.entity.Submission;
import com.rcs.onboarding.common.SubmissionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface SubmissionRepository extends JpaRepository<Submission, Long> {

    Optional<Submission> findById(Long id);
    List<Submission> findByCustomerId(String customerId);
    List<Submission> findByStatus(SubmissionStatus status);

    List<Submission> findByCreatedAtBetween(java.time.LocalDateTime start, java.time.LocalDateTime end);
}

