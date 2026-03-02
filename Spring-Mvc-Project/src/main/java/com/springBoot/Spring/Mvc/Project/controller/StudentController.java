package com.springBoot.Spring.Mvc.Project.controller;
import java.util.*;

import com.springBoot.Spring.Mvc.Project.DTO.AddStudentDto;
import com.springBoot.Spring.Mvc.Project.DTO.StudentDto;

import com.springBoot.Spring.Mvc.Project.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.function.Predicate;

@RequiredArgsConstructor
@RestController
@RequestMapping("/student")
public class StudentController {


    private final StudentService studentService;
    // dependency injection


    // get method
    @GetMapping
    public List<StudentDto> studentDetails(){
        return studentService.getAllStudents();
    }
    @GetMapping("/{id}")
    public String studentGetbyId(@PathVariable int id){
        return studentService.getStudentById(id);
    }

    @PostMapping
    public ResponseEntity<StudentDto> studentCreate(@RequestBody @Valid AddStudentDto addStudent){
        return ResponseEntity.status(HttpStatus.OK).body( studentService.createStudent(addStudent));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> studentDelete(@PathVariable int id){
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> updateStudent(@RequestBody AddStudentDto studentUpdate , @PathVariable int id){
        return ResponseEntity.status(HttpStatus.OK).body(studentService.updateStudent(id,studentUpdate));
    }

}
