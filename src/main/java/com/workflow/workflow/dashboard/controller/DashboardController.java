package com.workflow.workflow.dashboard.controller;

import com.workflow.workflow.dashboard.dto.DashboardSummary;
import com.workflow.workflow.employee.repository.DepartmentRepository;
import com.workflow.workflow.employee.repository.EmployeeRepository;
import com.workflow.workflow.leave.model.LeaveRequest;
import com.workflow.workflow.leave.repository.LeaveRepository;
import com.workflow.workflow.recruitment.model.JobPosting;
import com.workflow.workflow.recruitment.repository.ApplicantRepository;
import com.workflow.workflow.recruitment.repository.JobPostingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final LeaveRepository leaveRepository;
    private final JobPostingRepository jobPostingRepository;
    private final ApplicantRepository applicantRepository;

    @GetMapping("/summary")
    @PreAuthorize("hasAnyRole('ADMIN', 'HR_MANAGER')")
    public ResponseEntity<DashboardSummary> getSummary() {
        long totalEmployees = employeeRepository.count();
        long totalDepartments = departmentRepository.count();
        long pendingLeaveRequests = leaveRepository.findByStatus(LeaveRequest.Status.PENDING, Pageable.unpaged()).getTotalElements();
        long openJobPostings = jobPostingRepository.findByStatus(JobPosting.Status.OPEN, Pageable.unpaged()).getTotalElements();
        long totalApplicants = applicantRepository.count();

        DashboardSummary summary = DashboardSummary.builder()
                .totalEmployees(totalEmployees)
                .totalDepartments(totalDepartments)
                .pendingLeaveRequests(pendingLeaveRequests)
                .openJobPostings(openJobPostings)
                .totalApplicants(totalApplicants)
                .build();

        return ResponseEntity.ok(summary);
    }
}
