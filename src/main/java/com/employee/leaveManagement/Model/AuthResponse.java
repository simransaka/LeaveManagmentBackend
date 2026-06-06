package com.employee.leaveManagement.Model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private String email;
    private String role;
    private Boolean loginStatus;
    private String userName;
    private String department;
    private String manager;
}
