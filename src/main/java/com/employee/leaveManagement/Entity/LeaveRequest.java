package com.employee.leaveManagement.Entity;

import java.util.Date;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class LeaveRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int leaveRequestId;
    private String emailId;
    private String leaveType;
    private int totalDaysOfLeave;
    private String startDate;
    private String endDate;
    private String reason;
    private Date appliedDate;
    private String status;
    private String approvedBy;
    private String adminEmailId;

} 
