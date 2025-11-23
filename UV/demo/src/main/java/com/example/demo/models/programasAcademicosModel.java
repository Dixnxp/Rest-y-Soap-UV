package com.example.demo.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "PROGRAMAS_ACADEMICOS")
public class programasAcademicosModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_programa")
    private Long idPrograma;

    @Column(name = "nombre", nullable = false, length = 255)
    private String nombre;

    @Enumerated(EnumType.STRING)
    @Column(name = "modalidad", nullable = false, length = 50)
    private Modalidad modalidad;

    public enum Modalidad {
        PRESENCIAL,
        VIRTUAL,
        MIXTA
    }

    // Constructor sin argumentos
    public programasAcademicosModel() {
    }

    // Constructor con argumentos
    public programasAcademicosModel(String nombre, Modalidad modalidad) {
        this.nombre = nombre;
        this.modalidad = modalidad;
    }

    // Getters y Setters
    public Long getIdPrograma() {
        return idPrograma;
    }

    public void setIdPrograma(Long idPrograma) {
        this.idPrograma = idPrograma;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Modalidad getModalidad() {
        return modalidad;
    }

    public void setModalidad(Modalidad modalidad) {
        this.modalidad = modalidad;
    }
}