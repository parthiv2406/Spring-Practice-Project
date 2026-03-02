package com.example.EmployeeManagement.service;

import com.example.EmployeeManagement.dto.AddEmpDto;
import com.example.EmployeeManagement.dto.EmpDto;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface EmpService {
    public List<EmpDto> getAllEmp();

    String getEmpById(int id);

   EmpDto createEmp(AddEmpDto addEmp);

   EmpDto updateEmp(int id, AddEmpDto addEmp);
}
