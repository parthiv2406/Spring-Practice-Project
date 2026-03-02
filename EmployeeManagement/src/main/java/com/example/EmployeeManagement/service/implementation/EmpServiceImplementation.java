package com.example.EmployeeManagement.service.implementation;

import com.example.EmployeeManagement.configuration.ModelMapperConfig;
import com.example.EmployeeManagement.dto.AddEmpDto;
import com.example.EmployeeManagement.dto.EmpDto;
import com.example.EmployeeManagement.entity.EmpEntity;
import com.example.EmployeeManagement.repository.EmpRepository;
import com.example.EmployeeManagement.service.EmpService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
@AllArgsConstructor
public class EmpServiceImplementation implements EmpService {
    EmpRepository emprepo;
    ModelMapper model;
    @Override
    public List<EmpDto> getAllEmp(){
        List<EmpEntity> empEntityList = emprepo.findAll();
        List<EmpDto> empdtoList = empEntityList.stream()
                .map(emp->model.map(emp,EmpDto.class))
                .toList();

        return empdtoList;
    }

    @Override
    public String getEmpById(int id) {
        EmpEntity emp = emprepo.findById(id).orElseThrow(IllegalArgumentException::new);
        EmpDto empdto = model.map(emp,EmpDto.class);
        return empdto.getName();

    }


    // post mapping controller api
    @Override
    public EmpDto createEmp(AddEmpDto addEmp) {
        EmpEntity employee = model.map(addEmp,EmpEntity.class);
        EmpEntity newEmp = emprepo.save(employee);
        return model.map(newEmp,EmpDto.class);
    }

    @Override
    public EmpDto updateEmp(int id, AddEmpDto addEmp) {
      EmpEntity employee = emprepo.findById(id).orElseThrow(()->new IllegalArgumentException("Id not found"));

    }


}
