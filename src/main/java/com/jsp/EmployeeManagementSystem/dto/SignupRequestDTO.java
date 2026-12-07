package com.jsp.EmployeeManagementSystem.dto;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class SignupRequestDTO {

    @NotNull(message = "name should not be null")
      private String name;

    @Min(value = 10,message = "age is belwo 10")
     @Max(value = 50,message = "age is above 50")
    private int age;

    @Email(message = "invalid email")
    private String email;

    @NotEmpty(message = "password should not be empty")
    private String password;



}
