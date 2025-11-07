package com.example.EmployeeService.controller;

import com.example.EmployeeService.DTO.EmployeResponse;
import com.example.EmployeeService.DTO.EmployeeDTO;
import com.example.EmployeeService.entity.employee;
import com.example.EmployeeService.service.empServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.lang.annotation.Repeatable;
import java.util.List;

@RestController
@RequestMapping("/api/employee")
public class employeeController {
      @Autowired
      empServiceImp service ;
      @PostMapping
      public ResponseEntity<EmployeeDTO> createEmployee(@RequestBody  EmployeeDTO dto){
           EmployeeDTO dt = service.createEmployee(dto);
           return  ResponseEntity.ok(dt);
      }

      @GetMapping
      public ResponseEntity<List<EmployeeDTO>>getEmployee(){
            return ResponseEntity.ok(service.getEmployee());
      }
      @GetMapping("/{id}")
      public ResponseEntity<EmployeResponse> getById(@PathVariable Long id ){
            return ResponseEntity.ok(service.getById(id));
      }
}
