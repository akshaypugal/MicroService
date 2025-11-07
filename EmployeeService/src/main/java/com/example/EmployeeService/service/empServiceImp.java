package com.example.EmployeeService.service;

import com.example.EmployeeService.Client.ManagerClient;
import com.example.EmployeeService.DTO.EmployeResponse;
import com.example.EmployeeService.DTO.EmployeeDTO;
import com.example.EmployeeService.DTO.ManagerDTO;
import com.example.EmployeeService.entity.employee;
import com.example.EmployeeService.repository.employeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class empServiceImp implements IempService{
    @Autowired
    employeeRepository repo ;
    @Autowired
     ModelMapper mapper;
    @Autowired
    ManagerClient manager ;
    @Override
    public EmployeeDTO createEmployee(EmployeeDTO dto) {
         employee emp = mapper.map(dto  , employee.class);
         employee emp2 = repo.save(emp) ;
         return mapper.map(emp2 , EmployeeDTO.class);
    }

    @Override
    public List<EmployeeDTO> getEmployee() {
        return repo.findAll().stream().map(m -> mapper.map(m , EmployeeDTO.class)).toList();
    }

    @Override
    public EmployeResponse getById(Long id) {
         employee emp =  repo.findById(id).orElseThrow(null);
        EmployeResponse reponse = mapper.map(emp , EmployeResponse.class);
        if(emp.getMid() != null){
            ManagerDTO managerDTO = manager.findById(emp.getMid());
            if(managerDTO != null){
                reponse.setMid(managerDTO.getMid());
                reponse.setMname(managerDTO.getMname());
            }
        }
         return reponse;
    }
}
