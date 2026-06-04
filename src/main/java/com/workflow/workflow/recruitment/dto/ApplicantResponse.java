package com.workflow.workflow.recruitment.dto;

import com.workflow.workflow.recruitment.model.Applicant;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApplicantResponse {
    private Long id;
    private Long jobPostingId;
    private String fullName;
    private String email;
    private String resumeUrl;
    private Applicant.Status status;
    private String notes;
    private LocalDateTime createdAt;
}
