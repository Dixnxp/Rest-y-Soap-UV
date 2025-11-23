package com.example.demo.models;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.FetchType;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "CALIFICACIONES")
public class calificacionesModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_calificaciones")
    private Long idCalificaciones;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_curso", nullable = false)
    private cursosOnlineModel curso;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = false)
    private usuariosModel usuario;

    @Column(name = "calificacion", nullable = false)
    private Boolean calificacion;

    @Column(name = "fecha_registro", nullable = false)
    private LocalDateTime fechaRegistro;

    // Constructor sin argumentos
    public calificacionesModel() {
    }

    // Constructor con argumentos
    public calificacionesModel(cursosOnlineModel curso, usuariosModel usuario, Boolean calificacion, LocalDateTime fechaRegistro) {
        this.curso = curso;
        this.usuario = usuario;
        this.calificacion = calificacion;
        this.fechaRegistro = fechaRegistro;
    }

    // Getters y Setters
    public Long getIdCalificaciones() {
        return idCalificaciones;
    }

    public void setIdCalificaciones(Long idCalificaciones) {
        this.idCalificaciones = idCalificaciones;
    }

    public cursosOnlineModel getCurso() {
        return curso;
    }

    public void setCurso(cursosOnlineModel curso) {
        this.curso = curso;
    }

    public usuariosModel getUsuario() {
        return usuario;
    }

    public void setUsuario(usuariosModel usuario) {
        this.usuario = usuario;
    }

    public Boolean getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(Boolean calificacion) {
        this.calificacion = calificacion;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
}