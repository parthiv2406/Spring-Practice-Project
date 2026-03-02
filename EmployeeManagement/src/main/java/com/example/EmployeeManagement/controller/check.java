package com.example.EmployeeManagement.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class check {
    @GetMapping("/emp")
    String checkAll(){
        return "OK ALL done";
    }
}
