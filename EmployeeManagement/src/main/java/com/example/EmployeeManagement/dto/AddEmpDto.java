package com.example.EmployeeManagement.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AddEmpDto {
    // add validation name should not be blank
    @NotBlank(message = "name must be filled")
    private String name;
    private int age;
    private String salary;
    private String Department;
}
