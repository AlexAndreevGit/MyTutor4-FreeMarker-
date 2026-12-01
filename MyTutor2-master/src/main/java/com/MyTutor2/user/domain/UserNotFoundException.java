package com.MyTutor2.user.domain;

public class UserNotFoundException extends Exception{

    public UserNotFoundException(String muserName) {
        super("User not found with username: " + muserName);
    }
}
