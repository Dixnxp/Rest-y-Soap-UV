package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.programasAcademicosModel;

@Repository
public interface programasAcademicosRepository extends JpaRepository<programasAcademicosModel, Long> {
}