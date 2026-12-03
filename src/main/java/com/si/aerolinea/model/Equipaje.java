package com.si.aerolinea.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
    @Column(unique = true)
    private String etiqueta;
    private Double pesoKg;
    private TipoEquipaje tipo;

    @ManyToOne
    @JoinColumn(name = "billete_id")
    private Billete billete;

    public Equipaje(String etiqueta, Double pesoKg, TipoEquipaje tipo) {
        this.etiqueta = etiqueta;
        this.pesoKg = pesoKg;
        this.tipo = tipo;
    }

    public Equipaje() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public void setEtiqueta(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public Double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(Double pesoKg) {
        this.pesoKg = pesoKg;
    }

    public TipoEquipaje getTipo() {
        return tipo;
    }

    public void setTipo(TipoEquipaje tipo) {
        this.tipo = tipo;
    }

    public Billete getBillete() {
        return billete;
    }

    public void setBillete(Billete billete) {
        this.billete = billete;
    }

    @Override
    public String toString() {
        return "Equipaje [id=" + id + ", etiqueta=" + etiqueta + ", pesoKg=" + pesoKg + ", tipo=" + tipo + "]";
    }

}
