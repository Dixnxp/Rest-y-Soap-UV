package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.usuariosModel;

@Repository
public interface usuariosRepository extends JpaRepository<usuariosModel, Long> {
    
}
