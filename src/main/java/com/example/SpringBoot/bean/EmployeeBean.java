package com.example.springboot.bean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class EmployeeBean {
    @Autowired
    private DepartmentBean departmentBean;

    public void displayEmployeeDetails() {
        System.out.println("Employee Name: John Doe");
        System.out.println("Department: " + departmentBean.getDepartmentName());
    }
}
