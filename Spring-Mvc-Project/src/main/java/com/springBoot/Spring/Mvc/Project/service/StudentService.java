package com.springBoot.Spring.Mvc.Project.service;

import com.springBoot.Spring.Mvc.Project.DTO.AddStudentDto;
import com.springBoot.Spring.Mvc.Project.DTO.StudentDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface StudentService {
    List<StudentDto> getAllStudents();

   String getStudentById(int id);

    StudentDto createStudent(AddStudentDto addStudent);

    void deleteStudent(int id);

    StudentDto updateStudent(int id,AddStudentDto studentUpdate);
}
