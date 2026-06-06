package com.employee.leaveManagement.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.employee.leaveManagement.Entity.Attendance;
import com.employee.leaveManagement.Model.AttendanceModel;
import com.employee.leaveManagement.Model.AttendenceDTO;
import com.employee.leaveManagement.Model.GetDataDTO;
import com.employee.leaveManagement.Service.AttendanceService;

import lombok.RequiredArgsConstructor;

@CrossOrigin("*")
@RestController
@RequestMapping("/leave")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService service;

    @PostMapping("/attendance/add")
    public Attendance markAttendance(@RequestBody AttendenceDTO attendenceDTO) {
        return service.add(attendenceDTO);
    }

    @GetMapping("/attendance/{emailId}")
    public List<GetDataDTO> getAttendanceHistory(@PathVariable("emailId") String emailId){
        return service.getAllByEmailId(emailId);
    }

    @GetMapping("/attendance")
    public List<GetDataDTO> getAttendanceDataDTOs(){
        return service.getAll();
    }
    
}
