package com.example.taskmanager.exception;

public class DuplicateUser extends  RuntimeException{
    public DuplicateUser(String message) {
        super(message);
    }
}
