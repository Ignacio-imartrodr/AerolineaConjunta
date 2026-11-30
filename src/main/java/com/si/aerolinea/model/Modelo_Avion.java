package com.si.aerolinea.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Modelo_Avion {
    @Id
    private Long id;
    private String fabricante;
    private String nombre;
    private Integer numFilas;
    private Integer asientosPorFila;
    private Integer autonomiaKm;

    public Modelo_Avion(String fabricante, String nombre, Integer numFilas, Integer asientosPorFila,
            Integer autonomiaKm) {
        this.fabricante = fabricante;
        this.nombre = nombre;
        this.numFilas = numFilas;
        this.asientosPorFila = asientosPorFila;
        this.autonomiaKm = autonomiaKm;
    }

    public Modelo_Avion() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getNumFilas() {
        return numFilas;
    }

    public void setNumFilas(Integer numFilas) {
        this.numFilas = numFilas;
    }

    public Integer getAsientosPorFila() {
        return asientosPorFila;
    }

    public void setAsientosPorFila(Integer asientosPorFila) {
        this.asientosPorFila = asientosPorFila;
    }

    public Integer getAutonomiaKm() {
        return autonomiaKm;
    }

    public void setAutonomiaKm(Integer autonomiaKm) {
        this.autonomiaKm = autonomiaKm;
    }

    @Override
    public String toString() {
        return "Modelo_Avion [id=" + id + ", fabricante=" + fabricante + ", nombre=" + nombre + ", numFilas=" + numFilas
                + ", asientosPorFila=" + asientosPorFila + ", autonomiaKm=" + autonomiaKm + "]";
    }

}
