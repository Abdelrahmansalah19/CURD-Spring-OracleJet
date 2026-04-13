package com.example.demo.repository;

import com.example.demo.entity.CrudEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CrudRepo extends JpaRepository<CrudEntity ,Long> {

}
