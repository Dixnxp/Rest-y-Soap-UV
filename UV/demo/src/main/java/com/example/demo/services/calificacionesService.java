package com.example.demo.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.calificacionesModel;
import com.example.demo.repositories.calificacionesRepository;

@Service
public class calificacionesService {
    @Autowired
    private calificacionesRepository calificacionesRepository;

    public List<calificacionesModel> getAllCalificaciones() {
        return calificacionesRepository.findAll();
    }

    public Optional<calificacionesModel> getCalificacionById(Long id) {
        return calificacionesRepository.findById(id);
    }

    public calificacionesModel saveCalificacion(calificacionesModel calificacion) {
        return calificacionesRepository.save(calificacion);
    }

    public void deleteCalificacion(Long id) {
        calificacionesRepository.deleteById(id);
    }
}