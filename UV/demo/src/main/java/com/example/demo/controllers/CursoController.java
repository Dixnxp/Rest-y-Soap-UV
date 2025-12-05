package com.example.demo.controllers;

import com.example.demo.models.Curso;
import com.example.demo.repositories.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/cursos")
@CrossOrigin(origins = "*")
public class CursoController {

    @Autowired
    private CursoRepository cursoRepository;

    @PostMapping
    public Curso registrarCurso(@RequestBody Curso curso) {
        return cursoRepository.save(curso);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Curso> obtenerCurso(@PathVariable Long id) {
        Optional<Curso> curso = cursoRepository.findById(id);
        if (curso.isPresent()) {
            return ResponseEntity.ok(curso.get());
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping
    public ResponseEntity<Map<String, String>> eliminarCurso(
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {

        Map<String, String> response = new HashMap<String, String>();
        
        if (nombre != null) {
            cursoRepository.deleteByNombre(nombre);
            response.put("mensaje", "Curso eliminado: " + nombre);
            return ResponseEntity.ok(response);
        } else if (fecha != null) {
            cursoRepository.deleteByFechaInicio(fecha);
            response.put("mensaje", "Cursos eliminados con fecha: " + fecha.toString());
            return ResponseEntity.ok(response);
        } else {
            response.put("error", "Debe proporcionar 'nombre' o 'fecha'");
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @GetMapping
    public Iterable<Curso> listarCursos() {
        return cursoRepository.findAll();
    }
}
