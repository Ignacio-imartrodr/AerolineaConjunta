package com.si.aerolinea.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table (name = "aviones")
public class Avion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String matricula;

    private LocalDate fechaFabricacion;
    
    @Column(nullable = false)
    private boolean activo;

    @ManyToOne(optional = true)
    @JoinColumn(name = "modelo_id", nullable = true)
    private ModeloAvion modelo;

    public Avion(String matricula, LocalDate fechaFabricacion, boolean activo, ModeloAvion modelo) {
        this.matricula = matricula;
        this.fechaFabricacion = fechaFabricacion;
        this.activo = activo;
        this.modelo = modelo;
    }

    public Avion() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public LocalDate getFechaFabricacion() {
        return fechaFabricacion;
    }

    public void setFechaFabricacion(LocalDate fechaFabricacion) {
        this.fechaFabricacion = fechaFabricacion;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public ModeloAvion getModelo() {
        return modelo;
    }

    public void setModelo(ModeloAvion modelo) {
        this.modelo = modelo;
    }

    @Override
    public String toString() {
        return "Avion [id=" + id + ", matricula=" + matricula + ", fechaFabricacion=" + fechaFabricacion + ", activo="
                + activo + "]";
    }
}
