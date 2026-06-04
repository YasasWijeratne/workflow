package com.workflow.workflow.employee.dto;

import com.workflow.workflow.auth.model.AppUser;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private AppUser.Role role;
    private Long departmentId;
    private LocalDateTime createdAt;
}
