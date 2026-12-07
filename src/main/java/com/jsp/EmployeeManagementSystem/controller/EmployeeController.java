package com.jsp.EmployeeManagementSystem.controller;

import com.jsp.EmployeeManagementSystem.dto.ResponceDTO;
import com.jsp.EmployeeManagementSystem.dto.ResponseStructure;
import com.jsp.EmployeeManagementSystem.dto.ProfileSummaryRequest;
import com.jsp.EmployeeManagementSystem.dto.ProfileSummaryResponse;
import com.jsp.EmployeeManagementSystem.dto.EmployeeEmailRequest;
import com.jsp.EmployeeManagementSystem.dto.EmployeeEmailResponse;
import com.jsp.EmployeeManagementSystem.dto.SignupRequestDTO;
import com.jsp.EmployeeManagementSystem.entity.Employee;
import com.jsp.EmployeeManagementSystem.service.EmployeeService;
import com.jsp.EmployeeManagementSystem.service.ProfileSummaryService;
import com.jsp.EmployeeManagementSystem.service.EmployeeEmailService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RestController
@RequestMapping("/employee")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;
    private final ProfileSummaryService profileSummaryService;
    private final EmployeeEmailService employeeEmailService;

    @PostMapping("/ai/profile-summary")
    public ResponseEntity<ProfileSummaryResponse> generateProfileSummary(
            @Valid @RequestBody ProfileSummaryRequest request) {
        return ResponseEntity.ok(new ProfileSummaryResponse(profileSummaryService.generate(request)));
    }

    @PostMapping("/ai/email")
    public ResponseEntity<EmployeeEmailResponse> generateEmployeeEmail(
            @Valid @RequestBody EmployeeEmailRequest request) {
        return ResponseEntity.ok(employeeEmailService.generate(request));
    }

    @PostMapping
    public ResponseEntity<ResponceDTO> createEmployee( @Valid @RequestBody SignupRequestDTO requestDTO){
        log.info("performing insert operation");

        return employeeService.createEmployee(requestDTO);
    }


    @PutMapping
    public  ResponseEntity<Employee> updateEmployee(@RequestBody Employee employee){
    return employeeService.updateEmployee(employee);
    }

    @GetMapping("/{id}")
    public ResponseEntity< ResponseStructure<Employee>> fetchEmployee(@PathVariable long id){
    return employeeService.fetchEmployee(id);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Employee> deleteEmployee(@PathVariable long id){
    return employeeService.deleteEmployee(id);
    }

    @PatchMapping
    public Employee updateEmployeEmail(@RequestHeader Long id,
                                     @RequestHeader String email){
        return employeeService.updateEmployeEmail(id,email);
    }

    @GetMapping("/fetchall")
    public ResponseEntity<List<Employee>> fetchAllEmployee(){
        log.info("performing fetchall operation ");
        return employeeService.fetchAllEmployee();
    }

    @GetMapping("/signin")
    public  ResponseEntity<Employee> SingIn(@RequestHeader String email,
                                            @RequestHeader String password){
        return employeeService.SingIn(email,password);
    }

















}
