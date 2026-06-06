package com.employee.leaveManagement.Model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReportModel {

    private Integer reportId;
    private Integer employeeId;
    
    private EmployeeModel employeeModel;
    private LeaveBalanceModel leaveBalanceModel;
    private List<LeaveRequestModel> leaveRequestModel;
   
}