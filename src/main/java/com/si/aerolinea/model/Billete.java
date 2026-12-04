package com.si.aerolinea.model;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "billetes", uniqueConstraints = { @UniqueConstraint(columnNames = { "vuelo_id", "asiento" }),
        @UniqueConstraint(columnNames = { "vuelo_id", "pasajero_id" }) })
public class Billete {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = true)
    private String asiento;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ClaseBillete clase;

    @Column(nullable = false)
    private BigDecimal precio;

    @Column(nullable = false)
    private boolean facturado;

    @Column(nullable = false)
    private boolean embarcado;

    @ManyToOne(optional = false)
    @JoinColumn(name = "reserva_id", nullable = false)
    private Reserva reserva;

    @ManyToOne(optional = false)
    @JoinColumn(name = "pasajero_id", nullable = false)
    private Pasajero pasajero;

    @ManyToOne(optional = false)
    @JoinColumn(name = "vuelo_id", nullable = false)
    private Vuelo vuelo;

    @OneToMany(mappedBy = "billete", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Equipaje> equipajes = new HashSet<>();

    public Billete(String asiento, ClaseBillete clase, BigDecimal precio, boolean facturado, boolean embarcado, Pasajero pasajero, Vuelo vuelo){
        if (precio == null) {
            throw new IllegalArgumentException("El precio no puede ser null");
        }
        if (clase == null) {
            throw new IllegalArgumentException("La clase no puede ser null");
        }
        if (pasajero == null) {
            throw new IllegalArgumentException("El pasajero no puede ser null");
        }
        if (vuelo == null) {
            throw new IllegalArgumentException("El vuelo no puede ser null");
        }
        this.pasajero = pasajero;
        this.vuelo = vuelo;
        if (asiento == null) {
            this.asiento = null;
        } else {
            setAsiento(asiento);
        }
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

    public String getAsiento() {
        return asiento;
    }

    public static String normalizarAsiento(String asiento) {
        if (asiento == null) {
            throw new IllegalArgumentException("El asiento no puede ser null");
        }

        asiento = asiento.trim().toUpperCase();

        if (!asiento.matches("[0-9]+[A-F]")) {
            throw new IllegalArgumentException("Formato de asiento no válido");
        }

        int fila;
        try {
            fila = Integer.valueOf(asiento.substring(0, asiento.length() - 1)); // Núm fila
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("formato de asiento no valido");
        }

        if (fila < 1) {
            throw new IllegalArgumentException("formato de asiento no valido");
        }

        return fila + asiento.substring(asiento.length() - 1);
    }

    public void setAsiento(String asiento) {
        asiento = normalizarAsiento(asiento);

        if (vuelo == null || vuelo.getAvion() == null
                || vuelo.getAvion().getModelo() == null) {
            throw new IllegalArgumentException(
                    "El vuelo debe tener avión y modelo para validar el asiento");
        }

        int fila = Integer.valueOf(asiento.substring(0, asiento.length() - 1));
        int letra = asiento.charAt(asiento.length() - 1) - 'A' + 1; // Asiento por fila

        ModeloAvion modelo = vuelo.getAvion().getModelo();
        Integer filas = modelo.getNumFilas();
        Integer asientosPorFila = modelo.getAsientosPorFila();

        if (letra > 6 || filas == null || asientosPorFila == null || fila > filas || letra > asientosPorFila) {
            throw new IllegalArgumentException("El asiento no existe en el avión");
        }

        this.asiento = asiento;
    }

    public ClaseBillete getClase() {
        return clase;
    }

    public BigDecimal getPrecio() {
        return precio;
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

    protected void asignarReserva(Reserva reserva) {
        if (reserva == null) {
            throw new IllegalArgumentException("La reserva no puede ser null");
        }
        if (this.reserva != null) {
            throw new IllegalStateException("El billete ya pertenece a una reserva");
        }

        this.reserva = reserva;
    }

    public Pasajero getPasajero() {
        return pasajero;
    }

    public Vuelo getVuelo() {
        return vuelo;
    }

    public Set<Equipaje> getEquipajes() {
        return Collections.unmodifiableSet(equipajes);
    }

    public void addEquipajes(Equipaje... equipajes) {
        if (equipajes == null) {
            throw new IllegalArgumentException("Equipajes no puede ser null");
        }

        for (Equipaje equipaje : equipajes) {
            if (equipaje == null) {
                throw new IllegalArgumentException("El equipaje no puede ser null");
            }
            if (equipaje.getBillete() != null && equipaje.getBillete() != this) {
                throw new IllegalStateException("El equipaje ya pertenece a otro billete");
            }
        }

        for (Equipaje equipaje : equipajes) {
            if (this.equipajes.add(equipaje)) {
                equipaje.asignarBillete(this);
            }
        }
    }

    @Override
    public String toString() {
        return "Billete [id=" + id + ", asiento=" + asiento + ", clase=" + clase + ", precio=" + precio + ", facturado="
                + facturado + ", embarcado=" + embarcado + "]";
    }

}
