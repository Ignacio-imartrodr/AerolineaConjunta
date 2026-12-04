package com.si.aerolinea.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "equipajes")
public class Equipaje {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String etiqueta;

    @Column(nullable = false)
    private Double pesoKg;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoEquipaje tipo;

    @ManyToOne(optional = false)
    @JoinColumn(name = "billete_id", nullable = false)
    private Billete billete;

    public Equipaje(String etiqueta, Double pesoKg, TipoEquipaje tipo) {
        setEtiqueta(etiqueta);
        setPesoKg(pesoKg);
        setTipo(tipo);
    }

    public Equipaje() {
    }

    public Long getId() {
        return id;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public void setEtiqueta(String etiqueta) {
        if (etiqueta == null) {
            throw new IllegalArgumentException("La etiqueta no puede ser null");
        }
        this.etiqueta = etiqueta;
    }

    public Double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(Double pesoKg) {
        if (pesoKg == null) {
            throw new IllegalArgumentException("El peso en Kg no puede ser null");
        }
        this.pesoKg = pesoKg;
    }

    public TipoEquipaje getTipo() {
        return tipo;
    }

    public void setTipo(TipoEquipaje tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("El tipo de equipaje no puede ser null");
        }

        this.tipo = tipo;
    }

    public Billete getBillete() {
        return billete;
    }

    protected void asignarBillete(Billete billete) {
        if (billete == null) {
            throw new IllegalArgumentException("El billete no puede ser null");
        }
        if (this.billete != null && this.billete != billete) {
            throw new IllegalStateException("El equipaje ya pertenece a otro billete");
        }

        this.billete = billete;
    }

    @Override
    public String toString() {
        return "Equipaje [id=" + id + ", etiqueta=" + etiqueta + ", pesoKg=" + pesoKg + ", tipo=" + tipo + "]";
    }

}
