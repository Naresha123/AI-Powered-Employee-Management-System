package com.jsp.EmployeeManagementSystem.entity;


import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
@JsonPropertyOrder({"id","name","age","email","password"})    // to get in proper order
public class Employee {
    @Id
    private  long id;
    @Column(name="empname")
    private String name;
    private int age;

//    @Column(unique = true)
    private String email;

    @Column(nullable = false)
    private String password;



}
