package com.workflow.workflow.recruitment.dto;

import com.workflow.workflow.recruitment.model.JobPosting;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobResponse {
    private Long id;
    private String title;
    private String description;
    private Long departmentId;
    private JobPosting.Status status;
    private Long createdBy;
    private LocalDateTime createdAt;
}
