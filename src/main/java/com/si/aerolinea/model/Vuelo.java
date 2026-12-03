package com.si.aerolinea.model;

import java.time.LocalDateTime;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "vuelos", uniqueConstraints = @UniqueConstraint(columnNames = { "codigoVuelo", "salidaProgramada" }))
public class Vuelo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String codigoVuelo;

    @Column(nullable = false)
    private LocalDateTime salidaProgramada;

    @Column(nullable = false)
    private LocalDateTime llegadaProgramada;

    @Column(nullable = false)
    private String puertaEmbarque;

    @Column(nullable = false)
    private EstadoVuelo estado;

    @ManyToOne
    @JoinColumn(name = "avion_id")
    private Avion avion;

    @ManyToOne
    @JoinColumn(name = "origen_id")
    private Aeropuerto aeropuertoOrigen;

    @ManyToOne
    @JoinColumn(name = "destino_id")
    private Aeropuerto aeropuertoDestino;

    @ManyToMany
    @JoinTable(name = "vuelo_tripulacion")
    private Set<Tripulante> tripulantes;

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

    public Avion getAvion() {
        return avion;
    }

    public void setAvion(Avion avion) {
        this.avion = avion;
    }

    public Aeropuerto getAeropuertoOrigen() {
        return aeropuertoOrigen;
    }

    public void setAeropuertoOrigen(Aeropuerto aeropuertoOrigen) {
        this.aeropuertoOrigen = aeropuertoOrigen;
    }

    public Aeropuerto getAeropuertoDestino() {
        return aeropuertoDestino;
    }

    public void setAeropuertoDestino(Aeropuerto aeropuertoDestino) {
        this.aeropuertoDestino = aeropuertoDestino;
    }

    public Set<Tripulante> getTripulantes() {
        return tripulantes;
    }

    public void setTripulantes(Set<Tripulante> tripulantes) {
        this.tripulantes = tripulantes;
    }

    @Override
    public String toString() {
        return "Vuelo [id=" + id + ", codigoVuelo=" + codigoVuelo + ", salidaProgramada=" + salidaProgramada
                + ", llegadaProgramada=" + llegadaProgramada + ", puertaEmbarque=" + puertaEmbarque + ", estado="
                + estado + "]";
    }

}
