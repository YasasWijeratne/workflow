package com.workflow.workflow.recruitment.mapper;

import com.workflow.workflow.recruitment.dto.CreateJobRequest;
import com.workflow.workflow.recruitment.dto.JobResponse;
import com.workflow.workflow.recruitment.model.JobPosting;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface JobMapper {

    JobResponse toResponse(JobPosting jobPosting);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    JobPosting toEntity(CreateJobRequest request);
}
