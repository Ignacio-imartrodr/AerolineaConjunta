package com.si.aerolinea.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table (name = "pasajeros")
public class Pasajero {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String numPasaporte;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String apellidos;

    @Column(nullable = false)
    private String nacionalidad;

    @Column(nullable = false)
    private LocalDate fechaNacimiento;

    @Column(nullable = true)
    private String email;

    public Pasajero(String numPasaporte, String nombre, String apellidos, String nacionalidad,
            LocalDate fechaNacimiento, String email) {
        this.numPasaporte = numPasaporte;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.nacionalidad = nacionalidad;
        this.fechaNacimiento = fechaNacimiento;
        this.email = email;
    }

    public Pasajero() {
    }

    public Long getId() {
        return id;
    }

    public String getNumPasaporte() {
        return numPasaporte;
    }

    public void setNumPasaporte(String numPasaporte) {
        this.numPasaporte = numPasaporte;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }
        if (!(objeto instanceof Pasajero otro)) {
            return false;
        }
        return numPasaporte != null
                && numPasaporte.equals(otro.numPasaporte);
    }

    @Override
    public int hashCode() {
        return numPasaporte == null ? 0 : numPasaporte.hashCode();
    }

    @Override
    public String toString() {
        return "Pasajero [id=" + id + ", numPasaporte=" + numPasaporte + ", nombre=" + nombre + ", apellidos="
                + apellidos + ", nacionalidad=" + nacionalidad + ", fechaNacimiento=" + fechaNacimiento + ", email="
                + email + "]";
    }

}
