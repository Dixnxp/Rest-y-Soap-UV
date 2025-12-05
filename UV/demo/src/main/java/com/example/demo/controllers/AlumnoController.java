package com.example.demo.controllers;

import com.example.demo.models.Alumno;
import com.example.demo.repositories.AlumnoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/alumnos")
@CrossOrigin(origins = "*")
public class AlumnoController {

    @Autowired
    private AlumnoRepository alumnoRepository;

    // Registrar alumno
    @PostMapping
    public Alumno registrarAlumno(@RequestBody Alumno alumno) {
        return alumnoRepository.save(alumno);
    }

    // Consultar alumno por matrícula
    @GetMapping("/matricula/{matricula}")
    public ResponseEntity<Alumno> consultarPorMatricula(@PathVariable String matricula) {
        Optional<Alumno> alumno = alumnoRepository.findByMatricula(matricula);
        if (alumno.isPresent()) {
            return ResponseEntity.ok(alumno.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/matricula/{matricula}")
    public ResponseEntity<Alumno> editarAlumno(
            @PathVariable String matricula,
            @RequestBody Alumno alumnoNuevo) {

        Optional<Alumno> alumnoOpt = alumnoRepository.findByMatricula(matricula);
        if (!alumnoOpt.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        // Actualizar los datos del alumno existente
        Alumno alumno = alumnoOpt.get();
        alumno.setNombre(alumnoNuevo.getNombre());
        alumno.setApellidoPaterno(alumnoNuevo.getApellidoPaterno());
        alumno.setApellidoMaterno(alumnoNuevo.getApellidoMaterno());
        alumno.setCarrera(alumnoNuevo.getCarrera());
        alumno.setSemestre(alumnoNuevo.getSemestre());

        Alumno alumnoActualizado = alumnoRepository.save(alumno);
        return ResponseEntity.ok(alumnoActualizado);
    }

    // Listar todos
    @GetMapping
    public Iterable<Alumno> listarAlumnos() {
        return alumnoRepository.findAll();
    }
}
