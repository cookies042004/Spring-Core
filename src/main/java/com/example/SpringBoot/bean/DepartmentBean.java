package com.example.springboot.bean;

import org.springframework.stereotype.Component;

@Component
public class DepartmentBean {
    public String getDepartmentName() {
        return "Computer Science";
    }
}
