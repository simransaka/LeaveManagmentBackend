package com.employee.leaveManagement.Controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.servlet.http.HttpServletResponse;

import com.employee.leaveManagement.Model.AuthResponse;
import com.employee.leaveManagement.Model.LoginModel;
import com.employee.leaveManagement.Service.AuthService;

import lombok.RequiredArgsConstructor;

@CrossOrigin("*")
@RestController
@RequestMapping("auth")
@RequiredArgsConstructor
public class LoginController {

    HttpServletResponse response;
    
    private final AuthService authService;

    @PostMapping("/logIn")
    public ResponseEntity<AuthResponse> logIn(@RequestBody LoginModel loginModel){
        return ResponseEntity.ok(authService.logIn(loginModel));
    }

}
