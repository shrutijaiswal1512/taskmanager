package com.example.taskmanager.entity;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

//@AllArgsConstructor
@Data
public class ErrorResponse {
    LocalDateTime timeStamp;
    String errorMessage;
    String  errorDetail;
    String errorCode;

    public ErrorResponse(String errorMessage,String errorDetail,String errorCode) {
        this.errorMessage = errorMessage;
        this.errorDetail=errorDetail;
        this.errorCode=errorCode;
        this.timeStamp = LocalDateTime.now();
    }
}
