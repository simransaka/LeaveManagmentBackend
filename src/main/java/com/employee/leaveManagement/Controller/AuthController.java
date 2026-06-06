package com.employee.leaveManagement.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;

import com.employee.leaveManagement.Model.ChangePasswordModel;
import com.employee.leaveManagement.Model.SignUpModel;
import com.employee.leaveManagement.Model.UsersModel;
import com.employee.leaveManagement.Service.AuthService;

import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import lombok.RequiredArgsConstructor;

@CrossOrigin("*")
@RestController
@RequestMapping("auth")
@RequiredArgsConstructor
@Tag(name = "Auth Management", description = "Endpoints for managing users in the system")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signUp")
    public ResponseEntity<UsersModel> signUp(@RequestBody SignUpModel signUpModel){
        return new ResponseEntity<>(
            authService.signUp(signUpModel), HttpStatus.CREATED
        );
    }

    @PostMapping("/change/password")
    public String changePassword(@RequestBody ChangePasswordModel changePasswordModel){
        return authService.changePassword(changePasswordModel);
    }

}
