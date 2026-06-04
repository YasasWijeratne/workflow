package com.workflow.workflow.leave.dto;

import com.workflow.workflow.leave.model.LeaveRequest;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LeaveResponse {
    private Long id;
    private Long employeeId;
    private LeaveRequest.LeaveType leaveType;
    private LocalDate startDate;
    private LocalDate endDate;
    private LeaveRequest.Status status;
    private String reason;
    private Long reviewedBy;
    private LocalDateTime createdAt;
}
