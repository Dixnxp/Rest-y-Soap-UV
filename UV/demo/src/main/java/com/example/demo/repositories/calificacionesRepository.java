package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.calificacionesModel;

@Repository
public interface calificacionesRepository extends JpaRepository<calificacionesModel, Long> {
}