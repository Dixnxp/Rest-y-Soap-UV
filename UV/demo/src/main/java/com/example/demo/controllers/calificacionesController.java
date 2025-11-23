package com.example.demo.controllers;

import com.example.demo.models.calificacionesModel;
import com.example.demo.services.calificacionesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/calificaciones")
public class calificacionesController {

    @Autowired
    private calificacionesService calificacionesService;

    @GetMapping
    public List<calificacionesModel> getAllCalificaciones() {
        return calificacionesService.getAllCalificaciones();
    }

    @GetMapping("/{id}")
    public ResponseEntity<calificacionesModel> getCalificacionById(@PathVariable Long id) {
        Optional<calificacionesModel> calificacion = calificacionesService.getCalificacionById(id);
        return calificacion.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public calificacionesModel createCalificacion(@RequestBody calificacionesModel calificacion) {
        calificacion.setFechaRegistro(LocalDateTime.now());
        return calificacionesService.saveCalificacion(calificacion);
    }

    @PutMapping("/{id}")
    public ResponseEntity<calificacionesModel> updateCalificacion(@PathVariable Long id, @RequestBody calificacionesModel calificacionDetails) {
        Optional<calificacionesModel> calificacionOptional = calificacionesService.getCalificacionById(id);
        if (calificacionOptional.isPresent()) {
            calificacionesModel calificacionExistente = calificacionOptional.get();

            calificacionExistente.setCurso(calificacionDetails.getCurso());
            calificacionExistente.setUsuario(calificacionDetails.getUsuario());
            calificacionExistente.setCalificacion(calificacionDetails.getCalificacion());
            // La fecha de registro no se actualiza

            calificacionesModel updatedCalificacion = calificacionesService.saveCalificacion(calificacionExistente);
            return ResponseEntity.ok(updatedCalificacion);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCalificacion(@PathVariable Long id) {
        if (calificacionesService.getCalificacionById(id).isPresent()) {
            calificacionesService.deleteCalificacion(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}