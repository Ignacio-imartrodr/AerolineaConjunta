package com.si.aerolinea.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.si.aerolinea.model.Pasajero;
public interface PasajeroRepository extends JpaRepository<Pasajero, Long> {

}
