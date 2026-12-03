package com.si.aerolinea.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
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
    @Column(unique = true, nullable = false)
    private String localizador;
    @Column(nullable = false)
    private LocalDateTime fechaReserva;
    @Column(nullable = false)
    private String emailContacto;
    @Column(nullable = false)
    private BigDecimal importeTotal;

    @OneToMany(mappedBy = "reserva", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Billete> billetes;

    public Reserva(String localizador, LocalDateTime fechaReserva, String emailContacto, BigDecimal importeTotal) {
        this.localizador = localizador;
        this.fechaReserva = fechaReserva;
        this.emailContacto = emailContacto;
        this.importeTotal = importeTotal;
    }

    public Reserva() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getLocalizador() {
        return localizador;
    }

    public void setLocalizador(String localizador) {
        this.localizador = localizador;
    }

    public LocalDateTime getFechaReserva() {
        return fechaReserva;
    }

    public void setFechaReserva(LocalDateTime fechaReserva) {
        this.fechaReserva = fechaReserva;
    }

    public String getEmailContacto() {
        return emailContacto;
    }

    public void setEmailContacto(String emailContacto) {
        this.emailContacto = emailContacto;
    }

    public BigDecimal getImporteTotal() {
        return importeTotal;
    }

    public void setImporteTotal(BigDecimal importeTotal) {
        this.importeTotal = importeTotal;
    }

    public Set<Billete> getBilletes() {
        return billetes;
    }

    public void setBilletes(Set<Billete> billetes) {
        this.billetes = billetes;
    }

    @Override
    public String toString() {
        return "Reserva [id=" + id + ", localizador=" + localizador + ", fechaReserva=" + fechaReserva
                + ", emailContacto=" + emailContacto + ", importeTotal=" + importeTotal + "]";
    }

}
