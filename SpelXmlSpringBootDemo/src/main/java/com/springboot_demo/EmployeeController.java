package com.springboot_demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

	private final Employee employee;

    // Constructor Injection
    public EmployeeController(Employee employee) {
        this.employee = employee;
    }

    @GetMapping("/employee")
    public String getEmployee() {
        return employee.getDetails();
    }
	
}