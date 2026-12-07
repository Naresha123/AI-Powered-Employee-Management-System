package com.jsp.EmployeeManagementSystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class EmployeeEmailRequest {

    @NotNull
    private EmailType type;

    @NotBlank
    @Size(max = 100)
    private String employeeName;

    @Size(max = 120)
    private String jobTitle;

    @Size(max = 120)
    private String companyName;

    @Size(max = 1500)
    private String details;

    public enum EmailType {
        WELCOME,
        PROMOTION,
        APPRECIATION,
        LEAVE_APPROVAL
    }
}
