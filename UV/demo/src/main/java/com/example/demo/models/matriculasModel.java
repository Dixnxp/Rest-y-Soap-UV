package com.example.demo.models;

import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "matriculas")
public class matriculasModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_matricula")
    private Long idMatricula;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = false)
    private usuariosModel usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_programa", nullable = false)
    private programasAcademicosModel programaAcademico;

    @Column(name = "fecha_inscripcion", nullable = false)
    private LocalDateTime fechaInscripcion;

    @Enumerated(EnumType.STRING)
    @Column(name = "estatus", nullable = false, length = 20)
    private EstatusInscripcion estatus;

    public enum EstatusInscripcion {
        ACTIVA,
        FINALIZADA,
        CANCELADA
    }

    // Constructores
    public matriculasModel() {
    }

    public matriculasModel(usuariosModel usuario, programasAcademicosModel programaAcademico,
            LocalDateTime fechaInscripcion, EstatusInscripcion estatus) {
        this.usuario = usuario;
        this.programaAcademico = programaAcademico;
        this.fechaInscripcion = fechaInscripcion;
        this.estatus = estatus;
    }

    // Getters y Setters
    public Long getIdMatricula() {
        return idMatricula;
    }

    public void setIdMatricula(Long idMatricula) {
        this.idMatricula = idMatricula;
    }

    public usuariosModel getUsuario() {
        return usuario;
    }

    public void setUsuario(usuariosModel usuario) {
        this.usuario = usuario;
    }

    public programasAcademicosModel getProgramaAcademico() {
        return programaAcademico;
    }

    public void setProgramaAcademico(programasAcademicosModel programaAcademico) {
        this.programaAcademico = programaAcademico;
    }

    public LocalDateTime getFechaInscripcion() {
        return fechaInscripcion;
    }

    public void setFechaInscripcion(LocalDateTime fechaInscripcion) {
        this.fechaInscripcion = fechaInscripcion;
    }

    public EstatusInscripcion getEstatus() {
        return estatus;
    }

    public void setEstatus(EstatusInscripcion estatus) {
        this.estatus = estatus;
    }
}