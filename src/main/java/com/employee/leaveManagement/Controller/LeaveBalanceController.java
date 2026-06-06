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
import com.employee.leaveManagement.Model.LeaveBalanceModel;
import com.employee.leaveManagement.Service.LeaveBalanceService;

@CrossOrigin("*")
@RestController
@RequestMapping("/leave")
public class LeaveBalanceController {
    
    @Autowired
    private LeaveBalanceService service;

    @GetMapping("/balance")
    @ResponseBody
    public List<LeaveBalanceModel> getAllLeaveBalance(){
        return service.getAll();
    }

    @GetMapping("/balance/employee/{emailId}")
    @ResponseBody
    public LeaveBalanceModel getByIdLeaveBalance(@PathVariable String emailId){
        return service.getById(emailId);
    }

    @PostMapping("/balance/add")
    public LeaveBalanceModel addLeaveBalance(@RequestBody LeaveBalanceModel leaveBalanceModel){
        return service.add(leaveBalanceModel);
    }
    

}
