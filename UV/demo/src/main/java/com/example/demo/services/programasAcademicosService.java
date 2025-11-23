package com.example.demo.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.programasAcademicosModel;
import com.example.demo.repositories.programasAcademicosRepository;

@Service
public class programasAcademicosService {
    @Autowired
    private programasAcademicosRepository programasAcademicosRepository;

    public List<programasAcademicosModel> getAllProgramas() {
        return programasAcademicosRepository.findAll();
    }

    public Optional<programasAcademicosModel> getProgramaById(Long id) {
        return programasAcademicosRepository.findById(id);
    }

    public programasAcademicosModel savePrograma(programasAcademicosModel programa) {
        return programasAcademicosRepository.save(programa);
    }

    public void deletePrograma(Long id) {
        programasAcademicosRepository.deleteById(id);
    }
}