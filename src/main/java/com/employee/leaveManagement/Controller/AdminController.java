package com.employee.leaveManagement.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/user")
public class AdminController {

    @GetMapping("/admin/dashboard")
    public String admin(){
        return "Welcome Admin";
    }

}
