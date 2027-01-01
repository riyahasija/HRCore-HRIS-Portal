package com.workSync.workSync.exceptions;

public class UserAlreadyExistsException extends RuntimeException {
    public UserAlreadyExistsException(){
        super("Username Already Exists");
    }
}
