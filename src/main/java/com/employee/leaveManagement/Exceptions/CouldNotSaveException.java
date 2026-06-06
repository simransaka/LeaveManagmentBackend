package com.employee.leaveManagement.Exceptions;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class CouldNotSaveException extends RuntimeException{

    private String message;

    public CouldNotSaveException(String msg){
        super(msg);
        this.message = msg;
    }
    
}