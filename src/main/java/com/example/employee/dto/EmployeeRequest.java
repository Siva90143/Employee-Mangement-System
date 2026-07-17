package com.example.employee.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmployeeRequest {

    private String name;
    private String email;
    private String department;
    private String position;
    private Long salary;
    private String doj;
}