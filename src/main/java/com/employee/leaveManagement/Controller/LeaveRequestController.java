package com.employee.leaveManagement.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import com.employee.leaveManagement.Model.LeaveBalanceModel;
import com.employee.leaveManagement.Model.LeaveRequestModel;
import com.employee.leaveManagement.Service.LeaveRequestService;


@CrossOrigin("*")
@RestController
@RequestMapping("/leave")
public class LeaveRequestController {
    
    @Autowired
    private LeaveRequestService service;

    @GetMapping("/request")
    @ResponseBody
    public List<LeaveRequestModel> getAllLeaveRequest(){
        return service.getAll();
    }

    @GetMapping("/request/employee/{emailId}")
    @ResponseBody
    public List<LeaveRequestModel> getByIdLeaveRequest(@PathVariable String emailId){
        return service.getById(emailId);
    }

    @PostMapping("/request/add")
    public LeaveRequestModel addLeaveRequest(@RequestBody LeaveRequestModel leaveRequestModel){
        return service.add(leaveRequestModel);
    }
    
    @PatchMapping("/request/update/{leaveRequestId}")
    public LeaveRequestModel updateLeaveRequest(@PathVariable int leaveRequestId, @RequestBody LeaveRequestModel leaveRequestModel){
        return service.update(leaveRequestId, leaveRequestModel);
    }

}
