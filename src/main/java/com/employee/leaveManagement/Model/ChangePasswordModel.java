package com.employee.leaveManagement.Model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ChangePasswordModel {

    private String oldPassword;
    private String newPassword;
    private String emailId;

}
