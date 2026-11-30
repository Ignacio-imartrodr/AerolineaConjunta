package com.si.aerolinea.model;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Billete {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String asiento;
    private ClaseBillete clase;
    private BigDecimal precio;
    private boolean facturado;
    private boolean embarcado;

    public Billete(String asiento, ClaseBillete clase, BigDecimal precio, boolean facturado, boolean embarcado) {
        this.asiento = asiento;
        this.clase = clase;
        this.precio = precio;
        this.facturado = facturado;
        this.embarcado = embarcado;
    }

    public Billete() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getAsiento() {
        return asiento;
    }

    public void setAsiento(String asiento) {
        this.asiento = asiento;
    }

    public ClaseBillete getClase() {
        return clase;
    }

    public void setClase(ClaseBillete clase) {
        this.clase = clase;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public boolean isFacturado() {
        return facturado;
    }

    public void setFacturado(boolean facturado) {
        this.facturado = facturado;
    }

    public boolean isEmbarcado() {
        return embarcado;
    }

    public void setEmbarcado(boolean embarcado) {
        this.embarcado = embarcado;
    }

    @Override
    public String toString() {
        return "Billete [id=" + id + ", asiento=" + asiento + ", clase=" + clase + ", precio=" + precio + ", facturado="
                + facturado + ", embarcado=" + embarcado + "]";
    }

}
