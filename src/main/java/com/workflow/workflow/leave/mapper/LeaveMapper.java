package com.workflow.workflow.leave.mapper;

import com.workflow.workflow.leave.dto.CreateLeaveRequest;
import com.workflow.workflow.leave.dto.LeaveResponse;
import com.workflow.workflow.leave.model.LeaveRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface LeaveMapper {

    LeaveResponse toResponse(LeaveRequest leaveRequest);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "employeeId", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "reviewedBy", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    LeaveRequest toEntity(CreateLeaveRequest request);
}
