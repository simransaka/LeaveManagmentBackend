package com.employee.leaveManagement.Entity;

import java.util.Date;

import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int attendanceId;
    private int employeeId;
    private String employeeName;
    private String emailId;
    private LocalDate date;
    private LocalTime inTime;
    private LocalTime outTime;
    private Boolean inStatus;
    private String manager;

}
