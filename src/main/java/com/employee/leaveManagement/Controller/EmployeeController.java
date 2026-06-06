package com.employee.leaveManagement.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.employee.leaveManagement.Entity.Users;
import com.employee.leaveManagement.Model.EmployeeModel;
import com.employee.leaveManagement.Model.UsersModel;
import com.employee.leaveManagement.Service.EmployeeService;

@CrossOrigin("*")
@RestController
@RequestMapping("/leave")
public class EmployeeController {
    
    @Autowired
    private EmployeeService service;

    @GetMapping("/employee")
    @ResponseBody
    public List<EmployeeModel> getAllEmployees(){
        return service.getAll();
    }

    @GetMapping("/employee/id/{employeeId}")
    @ResponseBody
    public EmployeeModel getAnEmployee(@PathVariable int employeeId){
        return service.getById(employeeId);
    }

    @PostMapping("/employee/add")
    public EmployeeModel addEmployee(@RequestBody EmployeeModel employeeModel){
        return service.add(employeeModel);
    }
    
}
