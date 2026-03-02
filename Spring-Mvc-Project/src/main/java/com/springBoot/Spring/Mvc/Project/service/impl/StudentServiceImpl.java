package com.springBoot.Spring.Mvc.Project.service.impl;

import com.springBoot.Spring.Mvc.Project.DTO.AddStudentDto;
import com.springBoot.Spring.Mvc.Project.DTO.StudentDto;
import com.springBoot.Spring.Mvc.Project.entity.StudentEntity;
import com.springBoot.Spring.Mvc.Project.repository.StudentRepository;
import com.springBoot.Spring.Mvc.Project.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private  final  StudentRepository studentRepository;
    private final ModelMapper modelMap;
    @Override
    public List<StudentDto> getAllStudents() {
        List<StudentEntity> studentList = studentRepository.findAll();
        List<StudentDto> studentDtoList = studentList
                                        .stream()
                                        .map(student -> modelMap.map(student,StudentDto.class))
                                        .toList();


        return studentDtoList;
    }

    @Override
    public String getStudentById(int id) {
        StudentEntity student  = studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException());
        StudentDto stdto = modelMap.map(student,StudentDto.class);
        return stdto.getName();
    }

    @Override
    public StudentDto createStudent(AddStudentDto addStudent) {
        StudentEntity newStudent = modelMap.map(addStudent,StudentEntity.class);
        StudentEntity student =studentRepository.save(newStudent);
        return modelMap.map(student ,StudentDto.class);
    }

    @Override
    public void deleteStudent(int id) {
        if(!studentRepository.existsById(id)){
            throw  new IllegalArgumentException("Id is not present");
        }
        studentRepository.deleteById(id);
    }

    @Override
    public StudentDto updateStudent(int id, AddStudentDto studentUpdate) {
         StudentEntity student = studentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Id not found"));
         modelMap.map(studentUpdate,student);
         student = studentRepository.save(student);
         return modelMap.map(student,StudentDto.class);


    }
}
