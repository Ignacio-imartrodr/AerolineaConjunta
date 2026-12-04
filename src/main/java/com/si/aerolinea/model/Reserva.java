package com.si.aerolinea.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table (name = "reservas")
public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true, nullable = false, length = 6)
    private String localizador;
    @Column(nullable = false)
    private LocalDateTime fechaReserva;
    @Column(nullable = false)
    private String emailContacto;
    @Column(nullable = false)
    private BigDecimal importeTotal;

    @OneToMany(mappedBy = "reserva", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Billete> billetes = new HashSet<>();

    public Reserva(String localizador, LocalDateTime fechaReserva, String emailContacto, Billete... billetes) {
        if (localizador == null || localizador.length() != 6) {
            throw new IllegalArgumentException("El localizador debe ser 6 caracteres");
        }
        if (fechaReserva == null) {
            throw new IllegalArgumentException("La fecha de reserva no puede ser null");
        }
        this.localizador = localizador;
        this.fechaReserva = fechaReserva;
        setEmailContacto(emailContacto);
        this.importeTotal = BigDecimal.ZERO;

        if (billetes == null || billetes.length == 0) {
            throw new IllegalArgumentException("La reserva debe incluir al menos un billete");
        }

        for (Billete billete : billetes) {
            if (billete == null) {
                throw new IllegalArgumentException("El billete no puede ser null");
            }
            if (billete.getReserva() != null) {
                throw new IllegalArgumentException("El billete no puede estar ya reservado");
            }
            if (billete.getPrecio() == null) {
                throw new IllegalArgumentException("El precio del billete no puede ser null");
            }
        }
        for (Billete billete : billetes) {
            if (this.billetes.add(billete)) {
                billete.asignarReserva(this);
                this.importeTotal = this.importeTotal.add(billete.getPrecio());
            }
        }
    }

    protected Reserva() {
        this.importeTotal = BigDecimal.ZERO;
    }

    public Long getId() {
        return id;
    }

    public String getLocalizador() {
        return localizador;
    }

    public LocalDateTime getFechaReserva() {
        return fechaReserva;
    }

    public String getEmailContacto() {
        return emailContacto;
    }

    public void setEmailContacto(String emailContacto) {
        if (emailContacto == null) {
            throw new IllegalArgumentException("El email de contacto no puede ser nulo");
        }
        this.emailContacto = emailContacto;
    }

    public BigDecimal getImporteTotal() {
        return importeTotal;
    }

    public Set<Billete> getBilletes() {
        return Collections.unmodifiableSet(billetes);
    }

    @Override
    public String toString() {
        return "Reserva [id=" + id + ", localizador=" + localizador + ", fechaReserva=" + fechaReserva
                + ", emailContacto=" + emailContacto + ", importeTotal=" + importeTotal + "]";
    }

}
