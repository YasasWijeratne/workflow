package com.workflow.workflow.employee.mapper;

import com.workflow.workflow.employee.dto.CreateEmployeeRequest;
import com.workflow.workflow.employee.dto.EmployeeResponse;
import com.workflow.workflow.employee.dto.UpdateEmployeeRequest;
import com.workflow.workflow.employee.model.Employee;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {

    EmployeeResponse toResponse(Employee employee);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Employee toEntity(CreateEmployeeRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    void updateEntityFromRequest(UpdateEmployeeRequest request, @MappingTarget Employee employee);
}
