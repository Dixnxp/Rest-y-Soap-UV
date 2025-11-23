package com.example.demo.controllers;

import com.example.demo.models.usuariosModel;
import com.example.demo.services.usuariosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/usuarios")
public class usuariosController {
    @Autowired
    private usuariosService usuariosService;

    // Obtener todos los clientes
    @GetMapping
    public List<usuariosModel> getAllUsuarios() {
        return usuariosService.getAllUsuarios();
    }

    // Obtener un cliente por ID
    @GetMapping("/{id}")
    public ResponseEntity<usuariosModel> getUsuarioById(@PathVariable Long id) {
        Optional<usuariosModel> usuario = usuariosService.getUsuarioById(id);
        return usuario.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Crear un nuevo cliente
    @PostMapping
    public usuariosModel createUsuario(@RequestBody usuariosModel usuario) {
        // Establecemos la fecha de registro al momento de la creación.
        usuario.setFechaRegistro(LocalDateTime.now());
        return usuariosService.saveUsuario(usuario);
    }

    // Actualizar un cliente existente
    @PutMapping("/{id}")
    public ResponseEntity<usuariosModel> updateUsuario(@PathVariable Long id,
            @RequestBody usuariosModel usuarioDetails) {
        Optional<usuariosModel> usuarioOptional = usuariosService.getUsuarioById(id);
        if (usuarioOptional.isPresent()) {
            usuariosModel usuarioExistente = usuarioOptional.get();

            // Actualizamos los campos del cliente existente con los detalles proporcionados
            usuarioExistente.setNombre(usuarioDetails.getNombre());
            usuarioExistente.setApellidoPaterno(usuarioDetails.getApellidoPaterno());
            usuarioExistente.setApellidoMaterno(usuarioDetails.getApellidoMaterno());
            usuarioExistente.setCorreoElectronico(usuarioDetails.getCorreoElectronico());
            usuarioExistente.setTelefono(usuarioDetails.getTelefono());
            usuarioExistente.setRol(usuarioDetails.getRol());
            usuarioExistente.setEstatus(usuarioDetails.getEstatus());

            // La fecha de registro no se actualiza

            usuariosModel updatedUsuario = usuariosService.saveUsuario(usuarioExistente);
            return ResponseEntity.ok(updatedUsuario);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Eliminar un cliente
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUsuario(@PathVariable Long id) {
        if (usuariosService.getUsuarioById(id).isPresent()) {
            usuariosService.deleteUsuario(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
