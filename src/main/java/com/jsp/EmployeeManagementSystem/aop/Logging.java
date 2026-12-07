package com.jsp.EmployeeManagementSystem.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class Logging {
    @Before("execution(* com.jsp.EmployeeManagementSystem..*(..))")
    public void test(JoinPoint joinPoint){
        log.info("from the method of logging");
        System.out.println("from the method ffof logging"+joinPoint.getSignature());

    }
    @After("execution(* com.jsp.EmployeeManagementSystem..*(..))")
    public void test1(JoinPoint joinPoint){
        log.info("from the method of logging after the excution");
        System.out.println("from the method oflogging after the excution"+ joinPoint.getSignature());

    }




}
