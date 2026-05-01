package com.example.taskmanager.exception;

import com.example.taskmanager.entity.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.dao.DataIntegrityViolationException;
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DuplicateUser.class)
    public ResponseEntity<ErrorResponse> duplicateExceptionHandler(DuplicateUser dx, WebRequest webRequest){

              ErrorResponse errorResponse=new ErrorResponse
                      ( dx.getMessage(),
                      webRequest.getDescription(false),
                      "DUPLICATE USER FOUND");

              return new ResponseEntity<>(errorResponse, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponse> userNotFound(UserNotFoundException userNotFoundException,
                                                      WebRequest webRequest){

        ErrorResponse errorResponse=new ErrorResponse
                (userNotFoundException.getMessage(),
                        webRequest.getDescription(false),
                        " USER Not FOUND");

        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(DuplicateTask.class)
    public ResponseEntity<ErrorResponse> duplicateTask(DuplicateTask duplicateTask,WebRequest webRequest){
        ErrorResponse errorResponse=new ErrorResponse(
                duplicateTask.getMessage(),
                webRequest.getDescription(false),
                "task is all ready exist"


        );
        return new ResponseEntity<>(errorResponse,HttpStatus.CONFLICT);
    }

    @ExceptionHandler(TaskNotFound.class)
    public ResponseEntity<ErrorResponse> taskNotFound(TaskNotFound taskNotFound,WebRequest webRequest){
        ErrorResponse errorResponse =new ErrorResponse(
                taskNotFound.getMessage(),
                webRequest.getDescription(false),
                "searched task is not "
        );
        return new ResponseEntity<>(errorResponse,HttpStatus.NOT_FOUND);
    }

    // database handling you can same for password also but use in valid information
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> handleDB(DataIntegrityViolationException ex,WebRequest webRequest) {

        String message = "Database error";

        if (ex.getMostSpecificCause().getMessage().contains("email")) {
            message = "Email already exists";
        }

        ErrorResponse error = new ErrorResponse(
                ex.getMessage(),
                webRequest.getDescription(false),
                "TASK NOT FOUND"
        );

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }


}
