package com.example.taskmanager.exception;

public class DuplicateTask extends RuntimeException{
    public DuplicateTask(String message) {
        super(message);
    }
}
