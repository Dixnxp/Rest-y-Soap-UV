package com.example.demo.repositories;

import com.example.demo.models.Alumno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public interface AlumnoRepository extends JpaRepository<Alumno, Long> {

    Optional<Alumno> findByMatricula(String matricula);

    @Transactional
    void deleteByMatricula(String matricula);
}
