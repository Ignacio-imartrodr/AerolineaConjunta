package com.si.aerolinea.model;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "billetes", uniqueConstraints = { @UniqueConstraint(columnNames = { "vuelo_id, asiento" }),
        @UniqueConstraint(columnNames = { "vuelo_id", "pasajero_id" }) })
public class Billete {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = true)
    private String asiento;

    @Column(nullable = false)
    private ClaseBillete clase;

    @Column(nullable = false)
    private BigDecimal precio;

    @Column(nullable = false)
    private boolean facturado;

    @Column(nullable = false)
    private boolean embarcado;

    @ManyToOne
    @JoinColumn(name = "reserva_id", nullable = false)
    private Reserva reserva;

    @ManyToOne(optional = false)
    @JoinColumn(name = "pasajero_id", nullable = false)
    private Pasajero pasajero;

    @ManyToOne(optional = false)
    @JoinColumn(name = "vuelo_id", nullable = false)
    private Vuelo vuelo;

    @OneToMany(mappedBy = "billete", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Equipaje> equipajes;

    public Billete(String asiento, ClaseBillete clase, BigDecimal precio, boolean facturado, boolean embarcado) {
        this.asiento = asiento;
        this.clase = clase;
        this.precio = precio;
        this.facturado = facturado;
        this.embarcado = embarcado;
    }

    public Billete() {
    }

    public Long getId() {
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

    public Reserva getReserva() {
        return reserva;
    }

    public void setReserva(Reserva reserva) {
        this.reserva = reserva;
    }

    public Pasajero getPasajero() {
        return pasajero;
    }

    public void setPasajero(Pasajero pasajero) {
        this.pasajero = pasajero;
    }

    public Vuelo getVuelo() {
        return vuelo;
    }

    public void setVuelo(Vuelo vuelo) {
        this.vuelo = vuelo;
    }

    public Set<Equipaje> getEquipajes() {
        return equipajes;
    }

    public void setEquipajes(Equipaje... equipajes) {
        this.equipajes = new HashSet<>();
        for (Equipaje equipaje : equipajes) {
            this.equipajes.add(equipaje);
        }
    }

    @Override
    public String toString() {
        return "Billete [id=" + id + ", asiento=" + asiento + ", clase=" + clase + ", precio=" + precio + ", facturado="
                + facturado + ", embarcado=" + embarcado + "]";
    }

}
