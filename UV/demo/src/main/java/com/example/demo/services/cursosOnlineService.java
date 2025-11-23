package com.example.demo.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.cursosOnlineModel;
import com.example.demo.repositories.cursosOnlineRepository;

@Service
public class cursosOnlineService {
    @Autowired
    private cursosOnlineRepository cursosOnlineRepository;

    public List<cursosOnlineModel> getAllCursos() {
        return cursosOnlineRepository.findAll();
    }

    public Optional<cursosOnlineModel> getCursoById(Long id) {
        return cursosOnlineRepository.findById(id);
    }

    public cursosOnlineModel saveCurso(cursosOnlineModel curso) {
        return cursosOnlineRepository.save(curso);
    }

    public void deleteCurso(Long id) {
        cursosOnlineRepository.deleteById(id);
    }
}