package com.employee.leaveManagement.Model;

import com.employee.leaveManagement.Entity.Users;
import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EmployeeModel {

    private Integer employeeId;
    private String employeeName;
    private String department;
    private String jobRole;
    private String emailId;
    private String password;
    private String manager;
}
