package com.example.demo.service;

import com.example.demo.entity.CrudEntity;
import com.example.demo.repository.CrudRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CrudService {
    @Autowired
    private  CrudRepo crudRepo;

    //findAll
    public List<CrudEntity> findAll() {
        return crudRepo.findAll();
    }

    //findById
    public Optional<CrudEntity> findById(Long id) {
        return crudRepo.findById(id);
    }

    //Create new Data
    public CrudEntity save(CrudEntity crudEntity) {
        return crudRepo.save(crudEntity);
    }

    //Update Data
    public CrudEntity update(Long id, CrudEntity crudEntity) {
        if (crudRepo.existsById(id)) {
            crudEntity.setId(id);
            return crudRepo.save(crudEntity);
        }
        return null; // أو ممكن ترمي Exception مخصص
    }

    //Delete Data
    public void delete(CrudEntity crudEntity) {
        crudRepo.delete(crudEntity);
    }

    //DeleteById
    public void deleteById(Long id) {
        crudRepo.deleteById(id);
    }




}
