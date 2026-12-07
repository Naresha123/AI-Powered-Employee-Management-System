package com.jsp.EmployeeManagementSystem.repository;

import com.jsp.EmployeeManagementSystem.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Optional<Employee> findByEmailAndPassword(String email,String password);
   // existsByEmailAndPassword(String email, String password)
}
