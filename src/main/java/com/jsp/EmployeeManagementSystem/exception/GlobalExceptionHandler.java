package com.jsp.EmployeeManagementSystem.exception;


import com.jsp.EmployeeManagementSystem.dto.ResponseStructure;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmployeNotFoundException.class)

    public  String handlerEmployeNotFoundException(EmployeNotFoundException e){
        e.printStackTrace();
        return e.getMessage();
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseStructure<Map<String,String>>> handleValidException(MethodArgumentNotValidException e) {
        e.printStackTrace();
        List<FieldError>fieldErrors=e.getFieldErrors();



        Map<String,String> errors=new HashMap<>();
        for(FieldError fieldError:fieldErrors){
        errors.put(fieldError.getField(),fieldError.getDefaultMessage());
}
        ResponseStructure<Map<String,String>>responseStructure=new ResponseStructure<>();
        responseStructure.setStatusCode(HttpStatus.FAILED_DEPENDENCY.value());
        responseStructure.setData(errors);
        responseStructure.setMessage("vaidation exception occurs");

        return ResponseEntity.status(HttpStatus.FAILED_DEPENDENCY).body(responseStructure);

    }
}
