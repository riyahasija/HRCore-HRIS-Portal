package com.workSync.workSync.exceptions;

public class EmailAlreadyExistsException extends RuntimeException {
    public EmailAlreadyExistsException(){
        super("Email Already Exists");
    }
}
