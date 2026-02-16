package com.rcs.onboarding.submissions.dto;

import com.rcs.onboarding.common.FormType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubmissionRequestDTO {

    @NotBlank(message = "Customer ID is mandatory")
    private String customerId;

    @NotNull(message = "Form type must be specified (ORDER_FORM or QUALIFICATION_FORM)")
    private FormType formType;

    @NotNull(message = "Form data cannot be empty")
    private Map<String, Object> formData;

    // Example of explicit top-level fields for quick validation
    @NotBlank(message = "Organization Name is required")
    private String organizationName;

    private String brandName;
}
