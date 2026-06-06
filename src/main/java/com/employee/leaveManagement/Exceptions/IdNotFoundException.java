package com.employee.leaveManagement.Exceptions;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class IdNotFoundException extends RuntimeException{

    private String message;

    public IdNotFoundException(String msg){
        super(msg);
        this.message = msg;
    }
    
}
