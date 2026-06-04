package com.workflow.workflow.recruitment.repository;

import com.workflow.workflow.recruitment.model.Applicant;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApplicantRepository extends JpaRepository<Applicant, Long> {
    Page<Applicant> findByJobPostingId(Long jobPostingId, Pageable pageable);
    boolean existsByJobPostingIdAndEmail(Long jobPostingId, String email);
}
