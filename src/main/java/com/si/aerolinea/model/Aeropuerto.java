package com.si.aerolinea.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table (name = "aeropuertos")
public class Aeropuerto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 3)
    private String codigolata;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String ciudad;
    
    @Column(nullable = false)
    private String pais;

    public Aeropuerto(String codigolata, String nombre, String ciudad, String pais) {
        this.codigolata = codigolata;
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.pais = pais;
    }

    public Aeropuerto() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigolata() {
        return codigolata;
    }

    public void setCodigolata(String codigolata) {
        if (codigolata == null) {
            throw new IllegalArgumentException("El codigolata no puede ser null");
        }
        this.codigolata = codigolata.trim().toUpperCase();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    @Override
    public String toString() {
        return "Aeropuesto [id=" + id + ", codigolata=" + codigolata + ", nombre=" + nombre + ", ciudad=" + ciudad
                + ", pais=" + pais + "]";
    }

}
