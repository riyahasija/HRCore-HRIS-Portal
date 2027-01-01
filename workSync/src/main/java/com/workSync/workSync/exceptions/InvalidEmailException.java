package com.workSync.workSync.exceptions;

public class InvalidEmailException extends RuntimeException {
    public InvalidEmailException(){
        super("Invalid Email");
    }
}
