package com.example.springboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import com.example.springboot.bean.EmployeeBean;

@SpringBootApplication
public class Application {
	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Application.class, args);
        EmployeeBean employeeBean = context.getBean(EmployeeBean.class);
        employeeBean.displayEmployeeDetails();
	}

}
