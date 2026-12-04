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
    private String codigoIata;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String ciudad;
    
    @Column(nullable = false)
    private String pais;

    public Aeropuerto(String codigoIata, String nombre, String ciudad, String pais) {
        setCodigoIata(codigoIata);
        setNombre(nombre);
        setCiudad(ciudad);
        setPais(pais);
    }

    public Aeropuerto() {
    }

    public Long getId() {
        return id;
    }

    public String getCodigoIata() {
        return codigoIata;
    }

    public void setCodigoIata(String codigoIata) {
        if (codigoIata == null) {
            throw new IllegalArgumentException("El código IATA no puede ser null");
        }

        codigoIata = codigoIata.trim().toUpperCase();
        if (!codigoIata.matches("[A-Z]{3}")) {
            throw new IllegalArgumentException("El código IATA debe tener tres letras");
        }

        this.codigoIata = codigoIata;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null) {
            throw new IllegalArgumentException("El nombre no puede ser null");
        }
        this.nombre = nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        if (ciudad == null) {
            throw new IllegalArgumentException("La ciudad no puede ser null");
        }
        this.ciudad = ciudad.toUpperCase();
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        if (pais == null) {
            throw new IllegalArgumentException("El país no puede ser null");
        }
        this.pais = pais;
    }

    @Override
    public String toString() {
        return "Aeropuesto [id=" + id + ", codigolata=" + codigoIata + ", nombre=" + nombre + ", ciudad=" + ciudad
                + ", pais=" + pais + "]";
    }

}
