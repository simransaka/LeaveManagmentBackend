package com.employee.leaveManagement.Exceptions;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class NoDataFoundException extends RuntimeException{

    private String message;

    public NoDataFoundException(String msg){
        super(msg);
        this.message = msg;
    }
    
}