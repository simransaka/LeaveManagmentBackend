package com.employee.leaveManagement.Model;

import java.util.Date;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Setter
@Getter
public class GetDataDTO {

    private String emailId;
    private LocalDate date;
    private LocalTime inTime;
    private LocalTime outTime;
    private Boolean inStatus;
    private String manager;

}
