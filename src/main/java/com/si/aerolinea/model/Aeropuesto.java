package com.si.aerolinea.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Aeropuesto {
    @Id
    private Long id;
    @Column(unique = true)
    private String codigolata;
    private String nombre;
    private String ciudad;
    private String pais;

    public Aeropuesto(String codigolata, String nombre, String ciudad, String pais) {
        this.codigolata = codigolata;
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.pais = pais;
    }

    public Aeropuesto() {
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
        this.codigolata = codigolata;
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
