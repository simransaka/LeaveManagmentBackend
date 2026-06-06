package com.employee.leaveManagement.Model;

import lombok.Getter;
import lombok.Setter;

import com.employee.leaveManagement.Entity.Employee;
import com.employee.leaveManagement.Entity.Users;

import lombok.Data;

@Getter
@Setter
@Data
public class UsersModel {

   private Long userId;
   private String userName;
   private String emailId;
   private String role;
   private String password;
   private String department;
   private String jobRole;
   private Boolean loginStatus;
   private String manager;

}