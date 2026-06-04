package com.workflow.workflow.recruitment.mapper;

import com.workflow.workflow.recruitment.dto.ApplicantResponse;
import com.workflow.workflow.recruitment.dto.CreateApplicantRequest;
import com.workflow.workflow.recruitment.model.Applicant;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ApplicantMapper {

    ApplicantResponse toResponse(Applicant applicant);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "jobPostingId", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "notes", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Applicant toEntity(CreateApplicantRequest request);
}
