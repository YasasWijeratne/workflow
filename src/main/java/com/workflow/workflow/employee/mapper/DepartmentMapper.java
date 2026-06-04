package com.workflow.workflow.employee.mapper;

import com.workflow.workflow.employee.dto.DepartmentResponse;
import com.workflow.workflow.employee.model.Department;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DepartmentMapper {
    DepartmentResponse toResponse(Department department);
}
