package com.employee.leaveManagement.Model;

import lombok.Getter;
import lombok.Setter;
import lombok.Data;

@Getter
@Setter
@Data
public class SignUpModel {

   private String emailId;
   private String userName;
   private String password;
   private String role;
   private String department;
   
}
