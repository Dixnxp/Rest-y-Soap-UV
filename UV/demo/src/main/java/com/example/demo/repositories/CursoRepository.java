package com.example.demo.repositories;

import com.example.demo.models.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {

    @Transactional
    void deleteByNombre(String nombre);

    @Transactional
    void deleteByFechaInicio(LocalDate fechaInicio);
}
