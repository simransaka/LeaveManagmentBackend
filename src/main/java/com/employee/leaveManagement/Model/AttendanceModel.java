package com.employee.leaveManagement.Model;

import java.util.Date;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AttendanceModel {

    private Integer attendanceId;
    private Integer employeeId;
    private String employeeName;
    private String emailId;
    private LocalDate date;
    private LocalTime inTime;
    private LocalTime outTime;
    private Boolean inStatus;
    private String manager;

}
