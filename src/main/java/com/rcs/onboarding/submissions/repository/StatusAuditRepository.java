package com.rcs.onboarding.submissions.repository;

import com.rcs.onboarding.submissions.entity.StatusAudit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StatusAuditRepository extends JpaRepository<StatusAudit, Long> {
    List<StatusAudit> findBySubmissionIdOrderByTimestampDesc(Long submissionId);
}
