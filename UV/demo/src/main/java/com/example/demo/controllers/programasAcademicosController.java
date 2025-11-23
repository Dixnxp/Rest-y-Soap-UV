package com.example.demo.controllers;

import com.example.demo.models.programasAcademicosModel;
import com.example.demo.services.programasAcademicosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/programas-academicos")
public class programasAcademicosController {

    @Autowired
    private programasAcademicosService programasAcademicosService;

    @GetMapping
    public List<programasAcademicosModel> getAllProgramas() {
        return programasAcademicosService.getAllProgramas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<programasAcademicosModel> getProgramaById(@PathVariable Long id) {
        Optional<programasAcademicosModel> programa = programasAcademicosService.getProgramaById(id);
        return programa.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public programasAcademicosModel createPrograma(@RequestBody programasAcademicosModel programa) {
        return programasAcademicosService.savePrograma(programa);
    }

    @PutMapping("/{id}")
    public ResponseEntity<programasAcademicosModel> updatePrograma(@PathVariable Long id, @RequestBody programasAcademicosModel programaDetails) {
        Optional<programasAcademicosModel> programaOptional = programasAcademicosService.getProgramaById(id);
        if (programaOptional.isPresent()) {
            programasAcademicosModel programaExistente = programaOptional.get();

            programaExistente.setNombre(programaDetails.getNombre());
            programaExistente.setModalidad(programaDetails.getModalidad());

            programasAcademicosModel updatedPrograma = programasAcademicosService.savePrograma(programaExistente);
            return ResponseEntity.ok(updatedPrograma);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePrograma(@PathVariable Long id) {
        if (programasAcademicosService.getProgramaById(id).isPresent()) {
            programasAcademicosService.deletePrograma(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}