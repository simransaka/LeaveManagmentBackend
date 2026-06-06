package com.employee.leaveManagement.Model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Date;

@Data
@Getter
@Setter
public class AttendenceDTO {

    private Boolean captchaVerified;
    private String emailId;
    private LocalDate date;
    private String manager;

}
