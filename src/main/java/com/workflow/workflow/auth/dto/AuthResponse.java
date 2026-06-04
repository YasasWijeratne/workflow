package com.workflow.workflow.auth.dto;

import com.workflow.workflow.auth.model.AppUser;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private String email;
    private AppUser.Role role;
    private long expiresIn;
}
