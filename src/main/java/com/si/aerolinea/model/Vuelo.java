package com.si.aerolinea.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Vuelo {
    @Id
    private Long id;
    private String codigoVuelo;
    private LocalDateTime salidaProgramada;
    private LocalDateTime llegadaProgramada;
    private String puertaEmbarque;
    private EstadoVuelo estado;

    public Vuelo(String codigoVuelo, LocalDateTime salidaProgramada, LocalDateTime llegadaProgramada,
            String puertaEmbarque, EstadoVuelo estado) {
        this.codigoVuelo = codigoVuelo;
        this.salidaProgramada = salidaProgramada;
        this.llegadaProgramada = llegadaProgramada;
        this.puertaEmbarque = puertaEmbarque;
        this.estado = estado;
    }

    public Vuelo() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigoVuelo() {
        return codigoVuelo;
    }

    public void setCodigoVuelo(String codigoVuelo) {
        this.codigoVuelo = codigoVuelo;
    }

    public LocalDateTime getSalidaProgramada() {
        return salidaProgramada;
    }

    public void setSalidaProgramada(LocalDateTime salidaProgramada) {
        this.salidaProgramada = salidaProgramada;
    }

    public LocalDateTime getLlegadaProgramada() {
        return llegadaProgramada;
    }

    public void setLlegadaProgramada(LocalDateTime llegadaProgramada) {
        this.llegadaProgramada = llegadaProgramada;
    }

    public String getPuertaEmbarque() {
        return puertaEmbarque;
    }

    public void setPuertaEmbarque(String puertaEmbarque) {
        this.puertaEmbarque = puertaEmbarque;
    }

    public EstadoVuelo getEstado() {
        return estado;
    }

    public void setEstado(EstadoVuelo estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Vuelo [id=" + id + ", codigoVuelo=" + codigoVuelo + ", salidaProgramada=" + salidaProgramada
                + ", llegadaProgramada=" + llegadaProgramada + ", puertaEmbarque=" + puertaEmbarque + ", estado="
                + estado + "]";
    }

}
