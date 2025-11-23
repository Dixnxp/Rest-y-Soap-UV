package com.example.demo.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.usuariosModel;
import com.example.demo.repositories.usuariosRepository;

@Service
public class usuariosService {
    @Autowired
    private usuariosRepository usuariosRepository;
    
    public List<usuariosModel> getAllUsuarios() {
        return usuariosRepository.findAll();
    }

    public Optional<usuariosModel> getUsuarioById(Long id) {
        return usuariosRepository.findById(id);
    }

    public usuariosModel saveUsuario(usuariosModel usuario) {
        return usuariosRepository.save(usuario);
    }

    public void deleteUsuario(Long id) {
        usuariosRepository.deleteById(id);
    }

}
