package com.example.EmployeeManagement.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmpDto {
    private int id;
    private String name;
    private int age;
    private String salary;
    private String Department;
}
