package com.example.EmployeeService.Client;

import com.example.EmployeeService.DTO.ManagerDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "MANAGERSERVICE" , url = "http://localhost:9091/api/manager")
public interface ManagerClient {
     @GetMapping("/{mid}")
    public ManagerDTO findById(@PathVariable ("mid") Long mid);
}
