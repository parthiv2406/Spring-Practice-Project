package com.example.EmployeeManagement.controller;

import com.example.EmployeeManagement.dto.AddEmpDto;
import com.example.EmployeeManagement.dto.EmpDto;
import com.example.EmployeeManagement.service.EmpService;
import com.example.EmployeeManagement.service.implementation.EmpServiceImplementation;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Employee")
@AllArgsConstructor
public class EmpController {

    // add dependency injection of
    private final EmpService empservice;

    @GetMapping
    public List<EmpDto> getAllEmployee(){
        return empservice.getAllEmp();
    }

    // get employee by id
    @GetMapping("/{id}")
    public String getEmpById(@PathVariable int id){
        return empservice.getEmpById(id);
    }


    // create a entity post mapping
    @PostMapping
    public ResponseEntity<EmpDto> createEmp(@RequestBody AddEmpDto addEmp){
        return  ResponseEntity.status(HttpStatus.CREATED).body(empservice.createEmp(addEmp));
    }

}
