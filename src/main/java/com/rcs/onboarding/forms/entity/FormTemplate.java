package com.rcs.onboarding.forms.entity;

import com.rcs.onboarding.common.FormType;
import lombok.*;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "form_templates")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FormTemplate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private FormType type;

    private String version; // e.g., "v1.0"

    @Column(columnDefinition = "TEXT")
    private String schemaDefinition; // JSON representing the required fields

    private boolean active; // To mark the current latest version

    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}