package com.example.ManagerService.Service;

import com.example.ManagerService.Entity.Manager;
import com.example.ManagerService.ManagerDTO.ManagerDTO;
import com.example.ManagerService.Repository.ManagerRepository;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ManagerService implements IManagerService{
    @Autowired
    ModelMapper mapper ;
    @Autowired
    ManagerRepository repo ;



    @Override
    public ManagerDTO addManager(ManagerDTO Dto) {
         Manager m = mapper.map(Dto , Manager.class);
         return mapper.map(repo.save(m),ManagerDTO.class);

    }

    @Override
    public List<ManagerDTO> getManager() {
        return repo.findAll().stream().map(m -> mapper.map(m , ManagerDTO.class)).toList();
    }

    @Override
    public ManagerDTO findById(Long id) {
       Manager m =  repo.findById(id).orElse(null);
       return mapper.map(m , ManagerDTO.class);
    }
}
