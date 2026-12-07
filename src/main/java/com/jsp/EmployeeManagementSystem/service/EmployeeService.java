package com.jsp.EmployeeManagementSystem.service;

import com.jsp.EmployeeManagementSystem.dto.ResponceDTO;
import com.jsp.EmployeeManagementSystem.dto.ResponseStructure;
import com.jsp.EmployeeManagementSystem.dto.SignupRequestDTO;
import com.jsp.EmployeeManagementSystem.entity.Employee;
import com.jsp.EmployeeManagementSystem.exception.EmployeNotFoundException;
import com.jsp.EmployeeManagementSystem.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PatchMapping;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmployeeService {

private final ObjectMapper objectMapper;
    private final EmployeeRepository employeeRepository;

    public ResponseEntity<ResponceDTO> createEmployee(SignupRequestDTO requestDTO) {
//        return  ResponseEntity.status(200).body( employeeRepository.save(requestDTO));
//// insted of 200 i can write (HttpStatus.CREATED)

        Employee employee=objectMapper.convertValue(requestDTO,Employee.class  );
//         employee.setName(requestDTO.getName());
//         employee.setAge(requestDTO.getAge());
//         employee.setEmail(requestDTO.getEmail());
//         employee.setPassword(requestDTO.getPassword());

         Employee dbemploye=employeeRepository.save(employee);
   ResponceDTO responceDTO=objectMapper.convertValue(dbemploye,ResponceDTO.class);
//         ResponceDTO responceDTO=new ResponceDTO();
//         responceDTO.setId(dbemploye.getId());
//         responceDTO.setName(dbemploye.getName());
//         responceDTO.setEmail(dbemploye.getEmail());
//         responceDTO.setAge(dbemploye.getAge());

         return ResponseEntity.status(HttpStatus.CREATED).body(responceDTO);

    }

//    public String updateEmployee(Employee employee) {
//
//        if (employeeRepository.existsById(employee.getId())) {
//            employeeRepository.save(employee);
//            return "employee updated succesfully";
//        } else {
//            return "employe not found";
//        }
//    }

    public  ResponseEntity<Employee> updateEmployee(Employee employee) {
  Employee databaseEmployee  =employeeRepository.findById(employee.getId()).orElse(null);

          if(databaseEmployee!=null){
              Employee updatedEmployee = employeeRepository.save(employee);
              return ResponseEntity.status(HttpStatus.OK).body(updatedEmployee);
          }
          else {
              throw new EmployeNotFoundException("hey bro employe not found ");
          }
    }

////    public Employee fetchEmployee(long id) {
//       return employeeRepository.findById(id).orElse(null);
//
//    }

public ResponseEntity< ResponseStructure<Employee>> fetchEmployee(long id) {
   Employee employee=employeeRepository.findById(id).orElseThrow(
            ()-> new EmployeNotFoundException("the employe with give id doesnot exist"));




        ResponseStructure<Employee>employeeResponseStructure=new ResponseStructure<Employee>();
        employeeResponseStructure.setData(employee);
        employeeResponseStructure.setMessage("employe data fetched from database");
        employeeResponseStructure.setStatusCode(HttpStatus.FOUND.value());
        return new ResponseEntity<>(employeeResponseStructure,HttpStatus.FOUND) ;
    }






    public ResponseEntity<Employee> deleteEmployee(long id) {
Employee employee = employeeRepository.findById(id).orElseThrow(
                ()-> new EmployeNotFoundException("the employe with give id doesnot exist")
        );
        employeeRepository.delete(employee);
        return  ResponseEntity.status(HttpStatus.OK).body(employee);
    }


@PatchMapping()
    public Employee updateEmployeEmail(long id, String email) {
Employee employee =employeeRepository.findById(id).orElse(null);
        if(employee!=null){
            employee.setEmail(email);
            return employeeRepository.save(employee);
        }
        else{
            throw new EmployeNotFoundException("hey employe is not found");
        }

}

    public ResponseEntity<List<Employee>> fetchAllEmployee() {
        List<Employee> employees = employeeRepository.findAll();
    return ResponseEntity.status(HttpStatus.OK).body(employees);
    }




    public  ResponseEntity<Employee> SingIn(String email,String password){
    Employee employee= employeeRepository.findByEmailAndPassword(email,password).orElseThrow(
            ()-> new EmployeNotFoundException("the employe with give id doesnot exist"));

    return ResponseEntity.status(HttpStatus.OK).body(employee);



    }
}
