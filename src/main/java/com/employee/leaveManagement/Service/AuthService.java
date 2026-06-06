package com.employee.leaveManagement.Service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.employee.leaveManagement.Exceptions.BadCredentialsException;
import java.util.Optional;
import com.employee.leaveManagement.Exceptions.*;
import com.employee.leaveManagement.Repository.EmployeeRepo;
import com.employee.leaveManagement.Repository.LeaveBalanceRepo;
import com.employee.leaveManagement.Repository.TemporaryEmployeeRepo;
import com.employee.leaveManagement.Repository.UsersRepo;


import com.employee.leaveManagement.Entity.Employee;
import com.employee.leaveManagement.Entity.LeaveBalance;
import com.employee.leaveManagement.Entity.TemporaryEmployeeData;
import com.employee.leaveManagement.Entity.Users;
import com.employee.leaveManagement.Model.AuthResponse;
import com.employee.leaveManagement.Model.ChangePasswordModel;
import com.employee.leaveManagement.Model.EmployeeModel;
import com.employee.leaveManagement.Model.LoginModel;
import com.employee.leaveManagement.Model.SignUpModel;
import com.employee.leaveManagement.Model.UsersModel;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

   
    private final UsersRepo usersRepo;
    private final EmployeeRepo employeeRepo;

    private final ModelMapper modelMapper;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private final JwtService jwtService;

    private final LeaveBalanceRepo leaveBalanceRepo;

    public UsersModel signUp(SignUpModel signUpModel) {

        Optional<Users> user = usersRepo.findByEmailId(signUpModel.getEmailId());
        if (user.isPresent()) {
            throw new BadCredentialsException("User with emailId " + signUpModel.getEmailId() + " already exists.");
        }

        // Take data from signUpModel and convert it into a Users object
        Users mappedUsers = modelMapper.map(signUpModel, Users.class);

        mappedUsers.setPassword(passwordEncoder.encode(signUpModel.getPassword()));
        mappedUsers.setRole("admin");
        mappedUsers.setDepartment(signUpModel.getDepartment());
        mappedUsers.setLoginStatus(Boolean.TRUE);
        Users savedUser = usersRepo.save(mappedUsers);

        return modelMapper.map(savedUser, UsersModel.class);
    }

    public AuthResponse logIn(LoginModel loginModel) {

        Authentication authentication = authenticationManager.authenticate(
        new UsernamePasswordAuthenticationToken(loginModel.getEmailId(), loginModel.getPassword()));

        Users user = usersRepo.findByEmailId(loginModel.getEmailId())
            .orElseThrow(() -> new BadCredentialsException("User not found"));

        String token = jwtService.createToken(user);

        return new AuthResponse(token,
                user.getEmailId(),
                user.getRole(),user.getLoginStatus(), user.getUsername(),
                user.getDepartment(),
                user.getManager()
            );
    }
        
    public String changePassword(ChangePasswordModel changePasswordModel){
        Users user = usersRepo.findByEmailId(changePasswordModel.getEmailId())
            .orElseThrow(() -> new BadCredentialsException("Email ID not found"));
     
        Boolean isMatch = passwordEncoder.matches(changePasswordModel.getOldPassword(), user.getPassword());

        if(!isMatch){
            throw new BadCredentialsException("Old password is incorrect");
        }

        user.setPassword(passwordEncoder.encode(changePasswordModel.getNewPassword()));   
        user.setLoginStatus(Boolean.TRUE);
        

        Employee employee = new Employee();
        employee.setEmployeeName(user.getUsername());
        employee.setEmailId(changePasswordModel.getEmailId());
        employee.setDepartment(user.getDepartment());
        employee.setJobRole(user.getJobRole());
        employee.setManager(user.getManager());

        employeeRepo.save(employee);
        usersRepo.save(user);

        
        LeaveBalance leaveBalance = new LeaveBalance();
        leaveBalance.setEmailId(user.getEmailId());
        leaveBalance.setTotalCasualLeaves(12);
        leaveBalance.setTotalSickLeaves(10);
        leaveBalance.setRemainingCasualLeaves(12);
        leaveBalance.setRemainingSickLeaves(10);
        leaveBalance.setTotalEarnedLeaves(12);
        leaveBalance.setRemainingEarnedLeaves(12);
        leaveBalanceRepo.save(leaveBalance);

        return "Password updated successfully";
    }

}
