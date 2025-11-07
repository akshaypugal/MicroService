package com.example.EmployeeService.service;

import com.example.EmployeeService.DTO.EmployeResponse;
import com.example.EmployeeService.DTO.EmployeeDTO;
import com.example.EmployeeService.entity.employee;

import java.util.List;

public interface IempService {
    EmployeeDTO createEmployee(EmployeeDTO dto);
    List<EmployeeDTO>getEmployee();
    EmployeResponse getById(Long id);
}
