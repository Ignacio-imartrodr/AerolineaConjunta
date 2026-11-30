package com.si.aerolinea.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "modelos_avion")
public class ModeloAvion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "modelo_id")
    private Long id;

    @Column(nullable = false)
    private String fabricante;
    
    @Column(unique = true, nullable = false)
    private String nombre;
    
    @Column(nullable = false)
    private Integer numFilas;
    
    @Column(nullable = false)
    private Integer asientosPorFila;
    
    @Column(nullable = true)
    private Integer autonomiaKm;

    public ModeloAvion(String fabricante, String nombre, Integer numFilas, Integer asientosPorFila,
            Integer autonomiaKm) {
        this.fabricante = fabricante;
        this.nombre = nombre;
        this.numFilas = numFilas;
        this.asientosPorFila = asientosPorFila;
        this.autonomiaKm = autonomiaKm;
    }

    public ModeloAvion() {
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
