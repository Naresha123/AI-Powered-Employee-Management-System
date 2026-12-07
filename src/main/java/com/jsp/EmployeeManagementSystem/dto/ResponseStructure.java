package com.jsp.EmployeeManagementSystem.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ResponseStructure <T> {
    private LocalDateTime time;
    private int statusCode;
    private T data;
    private String message;


    public ResponseStructure(){
        this.time=LocalDateTime.now();
    }



}
