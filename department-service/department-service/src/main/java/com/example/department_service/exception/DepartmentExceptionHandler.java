package com.example.department_service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class DepartmentExceptionHandler {

    @ExceptionHandler(DepartmentNotFoundException.class)
    public ProblemDetail handleDDepartmentNotFoundException(DepartmentNotFoundException de){
        ProblemDetail pd=ProblemDetail.forStatus(HttpStatus.NOT_FOUND);
            pd.setTitle("Department Not Found");
            pd.setDetail(de.getMessage());
            return pd;
    }
}
