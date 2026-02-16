package com.rcs.onboarding.submissions.entity;

import com.rcs.onboarding.common.SubmissionStatus;
import lombok.*;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "status_audit_logs")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StatusAudit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long submissionId;

    @Enumerated(EnumType.STRING)
    private SubmissionStatus fromStatus;

    @Enumerated(EnumType.STRING)
    private SubmissionStatus toStatus;

    private String changedBy; // User ID or Email

    private String remarks;

    private LocalDateTime timestamp;

    @PrePersist
    protected void onCreate() {
        this.timestamp = LocalDateTime.now();
    }
}