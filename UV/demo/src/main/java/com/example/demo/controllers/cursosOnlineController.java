package com.example.demo.controllers;

import com.example.demo.models.cursosOnlineModel;
import com.example.demo.services.cursosOnlineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/cursos-online")
public class cursosOnlineController {

    @Autowired
    private cursosOnlineService cursosOnlineService;

    @GetMapping
    public List<cursosOnlineModel> getAllCursos() {
        return cursosOnlineService.getAllCursos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<cursosOnlineModel> getCursoById(@PathVariable Long id) {
        Optional<cursosOnlineModel> curso = cursosOnlineService.getCursoById(id);
        return curso.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public cursosOnlineModel createCurso(@RequestBody cursosOnlineModel curso) {
        return cursosOnlineService.saveCurso(curso);
    }

    @PutMapping("/{id}")
    public ResponseEntity<cursosOnlineModel> updateCurso(@PathVariable Long id, @RequestBody cursosOnlineModel cursoDetails) {
        Optional<cursosOnlineModel> cursoOptional = cursosOnlineService.getCursoById(id);
        if (cursoOptional.isPresent()) {
            cursosOnlineModel cursoExistente = cursoOptional.get();

            cursoExistente.setProgramaAcademico(cursoDetails.getProgramaAcademico());
            cursoExistente.setUsuario(cursoDetails.getUsuario());
            cursoExistente.setNombreCurso(cursoDetails.getNombreCurso());
            cursoExistente.setActivo(cursoDetails.getActivo());

            cursosOnlineModel updatedCurso = cursosOnlineService.saveCurso(cursoExistente);
            return ResponseEntity.ok(updatedCurso);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCurso(@PathVariable Long id) {
        if (cursosOnlineService.getCursoById(id).isPresent()) {
            cursosOnlineService.deleteCurso(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}