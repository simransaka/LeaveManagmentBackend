package com.employee.leaveManagement.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class LeaveBalance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int leaveBalanceId;
    private String emailId;
    private int totalCasualLeaves;
    private int totalSickLeaves;
    private int usedCasualLeaves;
    private int remainingCasualLeaves;
    private int usedSickLeaves;
    private int remainingSickLeaves;
    private int totalEarnedLeaves;
    private int remainingEarnedLeaves;
    private int usedEarnedLeaves;
    
}
