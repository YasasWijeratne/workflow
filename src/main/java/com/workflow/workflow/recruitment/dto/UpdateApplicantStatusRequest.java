package com.workflow.workflow.recruitment.dto;

import com.workflow.workflow.recruitment.model.Applicant;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateApplicantStatusRequest {

    @NotNull(message = "Status is required")
    private Applicant.Status status;

    private String notes;
}
