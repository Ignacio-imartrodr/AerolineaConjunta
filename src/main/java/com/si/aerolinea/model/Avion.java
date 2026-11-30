package com.si.aerolinea.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Avion {
    @Id
    private Long id;
    @Column(unique = true)
    private String matricula;
    private LocalDate fechaFabricacion;
    private boolean activo;

    public Avion(String matricula, LocalDate fechaFabricacion, boolean activo) {
        this.matricula = matricula;
        this.fechaFabricacion = fechaFabricacion;
        this.activo = activo;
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

    @Override
    public String toString() {
        return "Avion [id=" + id + ", matricula=" + matricula + ", fechaFabricacion=" + fechaFabricacion + ", activo="
                + activo + "]";
    }

}
