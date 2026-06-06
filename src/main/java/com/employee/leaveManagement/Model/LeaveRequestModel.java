package com.employee.leaveManagement.Model;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LeaveRequestModel {

    private Integer leaveRequestId;
    private String emailId;
    private String leaveType;
    private Integer totalDaysOfLeave;
    private String startDate;
    private String endDate;
    private String reason;
    private Date appliedDate;
    private String status;
    private String approvedBy;
    private String adminEmailId;
    
}