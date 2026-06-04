package com.workflow.workflow.recruitment.service;

import com.workflow.workflow.recruitment.dto.ApplicantResponse;
import com.workflow.workflow.recruitment.dto.CreateApplicantRequest;
import com.workflow.workflow.recruitment.dto.CreateJobRequest;
import com.workflow.workflow.recruitment.dto.JobResponse;
import com.workflow.workflow.recruitment.dto.UpdateApplicantStatusRequest;
import com.workflow.workflow.recruitment.mapper.ApplicantMapper;
import com.workflow.workflow.recruitment.mapper.JobMapper;
import com.workflow.workflow.recruitment.model.Applicant;
import com.workflow.workflow.recruitment.model.JobPosting;
import com.workflow.workflow.recruitment.repository.ApplicantRepository;
import com.workflow.workflow.recruitment.repository.JobPostingRepository;
import com.workflow.workflow.shared.exception.BadRequestException;
import com.workflow.workflow.shared.exception.DuplicateResourceException;
import com.workflow.workflow.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class RecruitmentService {

    private final JobPostingRepository jobPostingRepository;
    private final ApplicantRepository applicantRepository;
    private final JobMapper jobMapper;
    private final ApplicantMapper applicantMapper;

    public Page<JobResponse> getAllJobs(Pageable pageable) {
        return jobPostingRepository.findAll(pageable).map(jobMapper::toResponse);
    }

    public Page<JobResponse> getOpenJobs(Pageable pageable) {
        return jobPostingRepository.findByStatus(JobPosting.Status.OPEN, pageable).map(jobMapper::toResponse);
    }

    public JobResponse getJobById(Long id) {
        return jobPostingRepository.findById(id)
                .map(jobMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Job posting not found with id: " + id));
    }

    @Transactional
    public JobResponse createJob(Long createdBy, CreateJobRequest request) {
        JobPosting jobPosting = jobMapper.toEntity(request);
        jobPosting.setCreatedBy(createdBy);
        jobPosting.setStatus(JobPosting.Status.OPEN);

        jobPosting = jobPostingRepository.save(jobPosting);
        return jobMapper.toResponse(jobPosting);
    }

    @Transactional
    public JobResponse closeJob(Long id) {
        JobPosting jobPosting = jobPostingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job posting not found with id: " + id));

        if (jobPosting.getStatus() == JobPosting.Status.CLOSED) {
            throw new BadRequestException("Job posting is already closed");
        }

        jobPosting.setStatus(JobPosting.Status.CLOSED);
        jobPosting = jobPostingRepository.save(jobPosting);
        return jobMapper.toResponse(jobPosting);
    }

    @Transactional
    public void deleteJob(Long id) {
        if (!jobPostingRepository.existsById(id)) {
            throw new ResourceNotFoundException("Job posting not found with id: " + id);
        }
        jobPostingRepository.deleteById(id);
    }

    public Page<ApplicantResponse> getApplicantsByJob(Long jobId, Pageable pageable) {
        return applicantRepository.findByJobPostingId(jobId, pageable).map(applicantMapper::toResponse);
    }

    public ApplicantResponse getApplicantById(Long id) {
        return applicantRepository.findById(id)
                .map(applicantMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Applicant not found with id: " + id));
    }

    @Transactional
    public ApplicantResponse submitApplication(Long jobId, CreateApplicantRequest request) {
        JobPosting jobPosting = jobPostingRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job posting not found with id: " + jobId));

        if (jobPosting.getStatus() == JobPosting.Status.CLOSED) {
            throw new BadRequestException("Cannot apply to a closed job posting");
        }

        if (applicantRepository.existsByJobPostingIdAndEmail(jobId, request.getEmail())) {
            throw new DuplicateResourceException("You have already applied for this job");
        }

        Applicant applicant = applicantMapper.toEntity(request);
        applicant.setJobPostingId(jobId);
        applicant.setStatus(Applicant.Status.APPLIED);

        applicant = applicantRepository.save(applicant);
        return applicantMapper.toResponse(applicant);
    }

    @Transactional
    public ApplicantResponse updateApplicantStatus(Long applicantId, UpdateApplicantStatusRequest request) {
        Applicant applicant = applicantRepository.findById(applicantId)
                .orElseThrow(() -> new ResourceNotFoundException("Applicant not found with id: " + applicantId));

        if (request.getStatus() != null) {
            applicant.setStatus(request.getStatus());
        }
        if (request.getNotes() != null) {
            applicant.setNotes(request.getNotes());
        }

        applicant = applicantRepository.save(applicant);
        return applicantMapper.toResponse(applicant);
    }
}
