package com.jsp.EmployeeManagementSystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Data
public class ProfileSummaryRequest {

    @NotBlank
    @Size(max = 100)
    private String name;

    @NotBlank
    @Size(max = 120)
    private String jobTitle;

    private Integer yearsOfExperience;

    @NotEmpty
    @Size(max = 20)
    private List<@NotBlank @Size(max = 60) String> skills;

    @Size(max = 1000)
    private String achievements;
}
