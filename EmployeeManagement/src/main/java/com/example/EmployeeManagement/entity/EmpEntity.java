package com.example.EmployeeManagement.entity;

import com.example.EmployeeManagement.repository.EmpRepository;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "empdetails")
public class EmpEntity  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private int age;
    private String salary;
    private String Department;
}
