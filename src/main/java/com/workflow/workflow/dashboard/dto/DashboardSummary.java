package com.workflow.workflow.dashboard.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardSummary {
    private long totalEmployees;
    private long totalDepartments;
    private long pendingLeaveRequests;
    private long openJobPostings;
    private long totalApplicants;
}
