package com.workflow.workflow.recruitment.repository;

import com.workflow.workflow.recruitment.model.JobPosting;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobPostingRepository extends JpaRepository<JobPosting, Long> {
    Page<JobPosting> findByStatus(JobPosting.Status status, Pageable pageable);
    Page<JobPosting> findByDepartmentId(Long departmentId, Pageable pageable);
}
