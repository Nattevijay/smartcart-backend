package com.smartcart.userservice.exception;

public class UsernotFoundException
        extends RuntimeException {

    public UsernotFoundException(String message){
        super(message);
    }
}
