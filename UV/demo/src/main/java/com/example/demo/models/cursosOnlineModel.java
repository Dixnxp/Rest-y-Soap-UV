package com.example.demo.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "CURSOS_ONLINE")
public class cursosOnlineModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_curso")
    private Long idCurso;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_programa", nullable = false)
    private programasAcademicosModel programaAcademico;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = false)
    private usuariosModel usuario;

    @Column(name = "nombre_curso", nullable = false, length = 255)
    private String nombreCurso;

    @Enumerated(EnumType.STRING)
    @Column(name = "curso_activo", nullable = false, length = 20)
    private cursoActivo activo;

    public enum cursoActivo {
        SI,
        NO
    }

    // Constructor sin argumentos (requerido por JPA)
    public cursosOnlineModel() {
    }

    // Constructor con argumentos para crear nuevas instancias
    public cursosOnlineModel(programasAcademicosModel programaAcademico, usuariosModel usuario, String nombreCurso, cursoActivo activo) {
        this.programaAcademico = programaAcademico;
        this.usuario = usuario;
        this.nombreCurso = nombreCurso;
        this.activo = activo;
    }

    // Getters y Setters

    public Long getIdCurso() {
        return idCurso;
    }

    public void setIdCurso(Long idCurso) {
        this.idCurso = idCurso;
    }

    public programasAcademicosModel getProgramaAcademico() {
        return programaAcademico;
    }

    public void setProgramaAcademico(programasAcademicosModel programaAcademico) {
        this.programaAcademico = programaAcademico;
    }

    public usuariosModel getUsuario() {
        return usuario;
    }

    public void setUsuario(usuariosModel usuario) {
        this.usuario = usuario;
    }

    public String getNombreCurso() {
        return nombreCurso;
    }

    public void setNombreCurso(String nombreCurso) {
        this.nombreCurso = nombreCurso;
    }

    public cursoActivo getActivo() {
        return activo;
    }

    public void setActivo(cursoActivo activo) {
        this.activo = activo;
    }
}
