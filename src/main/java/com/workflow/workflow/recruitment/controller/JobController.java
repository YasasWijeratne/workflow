package com.workflow.workflow.recruitment.controller;

import com.workflow.workflow.recruitment.dto.ApplicantResponse;
import com.workflow.workflow.recruitment.dto.CreateApplicantRequest;
import com.workflow.workflow.recruitment.dto.CreateJobRequest;
import com.workflow.workflow.recruitment.dto.JobResponse;
import com.workflow.workflow.recruitment.dto.UpdateApplicantStatusRequest;
import com.workflow.workflow.recruitment.service.RecruitmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobController {

    private final RecruitmentService recruitmentService;

    @GetMapping
    public ResponseEntity<Page<JobResponse>> getAllJobs(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "DESC") String sortDirection
    ) {
        Sort sort = Sort.by(Sort.Direction.fromString(sortDirection), sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);
        return ResponseEntity.ok(recruitmentService.getAllJobs(pageable));
    }

    @GetMapping("/open")
    public ResponseEntity<Page<JobResponse>> getOpenJobs(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "DESC") String sortDirection
    ) {
        Sort sort = Sort.by(Sort.Direction.fromString(sortDirection), sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);
        return ResponseEntity.ok(recruitmentService.getOpenJobs(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobResponse> getJobById(@PathVariable Long id) {
        return ResponseEntity.ok(recruitmentService.getJobById(id));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'HR_MANAGER')")
    public ResponseEntity<JobResponse> createJob(
            @RequestParam Long createdBy,
            @Valid @RequestBody CreateJobRequest request
    ) {
        return new ResponseEntity<>(recruitmentService.createJob(createdBy, request), HttpStatus.CREATED);
    }

    @PutMapping("/{id}/close")
    @PreAuthorize("hasAnyRole('ADMIN', 'HR_MANAGER')")
    public ResponseEntity<JobResponse> closeJob(@PathVariable Long id) {
        return ResponseEntity.ok(recruitmentService.closeJob(id));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteJob(@PathVariable Long id) {
        recruitmentService.deleteJob(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{jobId}/applicants")
    @PreAuthorize("hasAnyRole('ADMIN', 'HR_MANAGER')")
    public ResponseEntity<Page<ApplicantResponse>> getApplicantsByJob(
            @PathVariable Long jobId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "DESC") String sortDirection
    ) {
        Sort sort = Sort.by(Sort.Direction.fromString(sortDirection), sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);
        return ResponseEntity.ok(recruitmentService.getApplicantsByJob(jobId, pageable));
    }

    @PostMapping("/{jobId}/applicants")
    public ResponseEntity<ApplicantResponse> submitApplication(
            @PathVariable Long jobId,
            @Valid @RequestBody CreateApplicantRequest request
    ) {
        return new ResponseEntity<>(recruitmentService.submitApplication(jobId, request), HttpStatus.CREATED);
    }

    @PutMapping("/applicants/{applicantId}/status")
    @PreAuthorize("hasAnyRole('ADMIN', 'HR_MANAGER')")
    public ResponseEntity<ApplicantResponse> updateApplicantStatus(
            @PathVariable Long applicantId,
            @Valid @RequestBody UpdateApplicantStatusRequest request
    ) {
        return ResponseEntity.ok(recruitmentService.updateApplicantStatus(applicantId, request));
    }
}
