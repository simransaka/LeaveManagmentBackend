package com.employee.leaveManagement.Service;

import java.lang.StackWalker.Option;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.employee.leaveManagement.Entity.Employee;
import com.employee.leaveManagement.Entity.Users;
import com.employee.leaveManagement.Exceptions.CouldNotSaveException;
import com.employee.leaveManagement.Exceptions.IdNotFoundException;
import com.employee.leaveManagement.Model.EmployeeModel;
import com.employee.leaveManagement.Model.UsersModel;
import com.employee.leaveManagement.Repository.EmployeeRepo;
import com.employee.leaveManagement.Repository.UsersRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserDashboardService {

    private final UsersRepo repo;
    private final EmployeeRepo employeeRepo;
    private final PasswordEncoder passwordEncoder;

    public UsersModel getUserData(String emailId){
        Optional<Users> user = repo.findByEmailId(emailId);
        if(!user.isPresent()){
            throw new IdNotFoundException("User with given EmailId not found");
        }
        UsersModel usersModel = new UsersModel();
        Users user1 = user.get();
        usersModel.setUserId(user1.getUserId());
        usersModel.setUserName(user1.getUsername());
        usersModel.setEmailId(emailId);
        usersModel.setRole(user1.getRole());
        usersModel.setDepartment(user1.getDepartment());
        usersModel.setJobRole(user1.getJobRole());
        usersModel.setManager(user1.getManager());
        
        return usersModel;
        
    }

    public UsersModel add(UsersModel usersModel){
        try{
            Users user = new Users();
            user.setEmailId(usersModel.getEmailId());
            user.setLoginStatus(Boolean.FALSE);
            user.setPassword(passwordEncoder.encode(usersModel.getPassword()));
            user.setRole("user");
            user.setUserName(usersModel.getUserName());
            user.setDepartment(usersModel.getDepartment());
            user.setJobRole(usersModel.getJobRole());
            user.setManager(usersModel.getManager());

            repo.save(user);

            UsersModel newModel = new UsersModel();
            newModel.setDepartment(user.getDepartment());
            newModel.setEmailId(user.getEmailId());
            newModel.setJobRole(user.getJobRole());
            newModel.setLoginStatus(user.getLoginStatus());
            newModel.setPassword(user.getPassword());
            newModel.setUserName(user.getUsername());
            newModel.setRole(user.getRole());
            newModel.setManager(user.getManager());

            return newModel;
        }catch(Exception e){
            throw new CouldNotSaveException("Failed to save data - " + e.getMessage());
        }
    }


}
