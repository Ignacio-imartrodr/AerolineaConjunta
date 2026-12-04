package com.si.aerolinea.model;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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

    @Column(nullable = true)
    private String puertaEmbarque;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoVuelo estado;

    @ManyToOne(optional = false)
    @JoinColumn(name = "avion_id", nullable = false)
    private Avion avion;

    @ManyToOne(optional = false)
    @JoinColumn(name = "origen_id", nullable = false)
    private Aeropuerto aeropuertoOrigen;
    
    @ManyToOne(optional = false)
    @JoinColumn(name = "destino_id", nullable = false)
    private Aeropuerto aeropuertoDestino;

    @ManyToMany
    @JoinTable(name = "vuelo_tripulacion")
    private Set<Tripulante> tripulantes = new HashSet<>();

    public Vuelo(String codigoVuelo, LocalDateTime salidaProgramada, LocalDateTime llegadaProgramada, String puertaEmbarque, Avion avion, Aeropuerto aeropuertoOrigen, Aeropuerto aeropuertoDestino) {
        if (codigoVuelo == null) {
            throw new IllegalArgumentException("El código del vuelo no puede ser null");
        }

        this.codigoVuelo = codigoVuelo;
        setSalidaProgramada(salidaProgramada);
        setLlegadaProgramada(llegadaProgramada);
        this.puertaEmbarque = puertaEmbarque;
        setAvion(avion);
        setAeropuertoOrigen(aeropuertoOrigen);
        setAeropuertoDestino(aeropuertoDestino);
        this.estado = EstadoVuelo.PROGRAMADO;
    }

    public Vuelo() {
    }

    public Long getId() {
        return id;
    }

    public String getCodigoVuelo() {
        return codigoVuelo;
    }

    public LocalDateTime getSalidaProgramada() {
        return salidaProgramada;
    }

    public void setSalidaProgramada(LocalDateTime salidaProgramada) {
        if (salidaProgramada == null) {
            throw new IllegalArgumentException("La salida programada no puede ser null");
        }
        this.salidaProgramada = salidaProgramada;
    }

    public LocalDateTime getLlegadaProgramada() {
        return llegadaProgramada;
    }

    public void setLlegadaProgramada(LocalDateTime llegadaProgramada) {
        if (llegadaProgramada == null) {
            throw new IllegalArgumentException("La llegada programada no puede ser null");
        }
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
        if (estado == null) {
            throw new IllegalArgumentException("El estado no puede ser null");
        }

        if (estado == EstadoVuelo.EMBARCANDO) {
            boolean tieneComandante = false;
            boolean tieneCopiloto = false;

            if (tripulantes != null) {
                for (Tripulante tripulante : tripulantes) {
                    if (!tieneComandante && tripulante.getPuesto() == Puesto.COMANDANTE) {
                        tieneComandante = true;
                    }
                    if (!tieneCopiloto && tripulante.getPuesto() == Puesto.COPILOTO) {
                        tieneCopiloto = true;
                    }
                    if (tieneCopiloto && tieneComandante) {
                        break;
                    }
                }
            }

            if (!tieneComandante || !tieneCopiloto) {
                throw new IllegalArgumentException("El vuelo debe tener un comandante y un copiloto antes de embarcar");
            }
        }

        this.estado = estado;
    }

    public Avion getAvion() {
        return avion;
    }

    public void setAvion(Avion avion) {
        if (avion == null) {
            throw new IllegalArgumentException("El avión no puede ser null");
        }
        this.avion = avion;
    }

    public Aeropuerto getAeropuertoOrigen() {
        return aeropuertoOrigen;
    }

    public void setAeropuertoOrigen(Aeropuerto aeropuertoOrigen) {
        if (aeropuertoOrigen == null) {
            throw new IllegalArgumentException("El aeropuerto de origen no puede ser null");
        }
        if (aeropuertoDestino != null && mismoAeropuerto(aeropuertoOrigen, aeropuertoDestino)) {
            throw new IllegalArgumentException("El aeropuerto de origen no puede ser el mismo que el de destino");
        }
        this.aeropuertoOrigen = aeropuertoOrigen;
    }

    public Aeropuerto getAeropuertoDestino() {
        return aeropuertoDestino;
    }

    public void setAeropuertoDestino(Aeropuerto aeropuertoDestino) {
        if (aeropuertoDestino == null) {
            throw new IllegalArgumentException("El aeropuerto de destino no puede ser null");
        }
        if (aeropuertoOrigen != null && mismoAeropuerto(aeropuertoOrigen, aeropuertoDestino)) {
            throw new IllegalArgumentException("El aeropuerto de destino no puede ser el mismo que el de origen");
        }
        this.aeropuertoDestino = aeropuertoDestino;
    }

    public Set<Tripulante> getTripulantes() {
        return Collections.unmodifiableSet(tripulantes);
    }

    public void addTripulante(Tripulante... tripulantes) {
        if (tripulantes == null) {
            throw new IllegalArgumentException("Tripulantes no puede ser null");
        }
        validarTripulacionModificable();

        for (Tripulante tripulante : tripulantes) {
            if (tripulante == null) {
                throw new IllegalArgumentException("El tripulante no puede ser null");
            }
            if (tripulante.getPuesto() == null) {
                throw new IllegalArgumentException("El puesto del tripulante no puede ser null");
            }
        }

        for (Tripulante tripulante : tripulantes) {
            this.tripulantes.add(tripulante);
        }
    }

    public void removeTripulante(Tripulante... tripulantes) {
        if (tripulantes == null) {
            throw new IllegalArgumentException("Tripulantes no puede ser null");
        }
        validarTripulacionModificable();
        
        for (Tripulante tripulante : tripulantes) {
            if (tripulante == null) {
                throw new IllegalArgumentException("El tripulante no puede ser null");
            }
        }

        for (Tripulante tripulante : tripulantes) {
            this.tripulantes.remove(tripulante);
        }
    }

    private void validarTripulacionModificable() {
        if (estado != EstadoVuelo.PROGRAMADO && estado != EstadoVuelo.RETRASADO) {
            throw new IllegalStateException(
                    "No se puede modificar la tripulación después de iniciar el embarque");
        }
    }

    private boolean mismoAeropuerto(Aeropuerto primero, Aeropuerto segundo) {
        if (primero == segundo) {
            return true;
        }
        if (primero == null || segundo == null) {
            return false;
        }

        return (primero.getId() != null && primero.getId().equals(segundo.getId()))
                || (primero.getCodigoIata() != null
                        && primero.getCodigoIata().equals(segundo.getCodigoIata()));
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }
        if (!(objeto instanceof Vuelo otro)) {
            return false;
        }
        return codigoVuelo != null && codigoVuelo.equals(otro.codigoVuelo);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(codigoVuelo);
    }

    @Override
    public String toString() {
        return "Vuelo [id=" + id + ", codigoVuelo=" + codigoVuelo + ", salidaProgramada=" + salidaProgramada
                + ", llegadaProgramada=" + llegadaProgramada + ", puertaEmbarque=" + puertaEmbarque + ", estado="
                + estado + "]";
    }

}
