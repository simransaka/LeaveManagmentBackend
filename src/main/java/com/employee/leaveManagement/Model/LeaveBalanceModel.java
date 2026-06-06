package com.employee.leaveManagement.Model;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LeaveBalanceModel {

    private Integer leaveBalanceId;
    private String emailId;
    private Integer totalCasualLeaves;
    private Integer totalSickLeaves;
    private Integer usedCasualLeaves;
    private Integer remainingCasualLeaves;
    private Integer usedSickLeaves;
    private Integer remainingSickLeaves;
    private Integer totalEarnedLeaves;
    private Integer remainingEarnedLeaves;
    private Integer usedEarnedLeaves;
  
}
