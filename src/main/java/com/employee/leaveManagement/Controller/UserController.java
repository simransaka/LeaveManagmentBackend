package com.employee.leaveManagement.Controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.employee.leaveManagement.Entity.Users;
import com.employee.leaveManagement.Model.UsersModel;
import com.employee.leaveManagement.Service.UserDashboardService;
import lombok.RequiredArgsConstructor;

@CrossOrigin("*")
@RestController
@RequestMapping("leave")
@RequiredArgsConstructor
public class UserController {

    private final UserDashboardService service;

    @GetMapping("user/dashboard/{emailId}")
    @ResponseBody
    public UsersModel getUser(@PathVariable String emailId ){
        return service.getUserData(emailId);
    }
    
    @PostMapping("user/add")
    public UsersModel addUser(@RequestBody UsersModel usersModel){
        return service.add(usersModel);
    }

}
