package com.example.ManagerService.Controller;


import com.example.ManagerService.Entity.Manager;
import com.example.ManagerService.ManagerDTO.ManagerDTO;
import com.example.ManagerService.Repository.ManagerRepository;
import com.example.ManagerService.Service.ManagerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
    @RequestMapping("/api/manager")
public class ManagerController {
    @Autowired
    ManagerRepository repo ;
    @Autowired
    ManagerService service ;
    @PostMapping
    public ResponseEntity<ManagerDTO> createManager(@RequestBody ManagerDTO managerDTO){
           return ResponseEntity.ok(service.addManager(managerDTO));
    }

    @GetMapping
    public ResponseEntity<List<ManagerDTO>>getManager(){
        return ResponseEntity.ok(service.getManager());
    }
    @GetMapping("/{id}")
    public ResponseEntity<ManagerDTO>getManagerByID(@PathVariable Long id){
         return ResponseEntity.ok(service.findById(id));
    }
}
