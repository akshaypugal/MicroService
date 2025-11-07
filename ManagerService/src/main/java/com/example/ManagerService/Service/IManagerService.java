package com.example.ManagerService.Service;

import com.example.ManagerService.Entity.Manager;
import com.example.ManagerService.ManagerDTO.ManagerDTO;

import java.util.List;

public interface IManagerService {
     ManagerDTO addManager(ManagerDTO Dto);
     List<ManagerDTO> getManager();
     ManagerDTO findById(Long id);
}
