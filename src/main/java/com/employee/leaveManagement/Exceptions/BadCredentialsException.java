package com.employee.leaveManagement.Exceptions;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class BadCredentialsException extends RuntimeException{

    private String message;

    public BadCredentialsException(String msg){
        super(msg);
        this.message = msg;
    }
}
