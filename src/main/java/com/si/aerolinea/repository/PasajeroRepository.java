package com.si.aerolinea.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.si.aerolinea.model.Pasajero;
import com.si.aerolinea.model.Reserva;
import com.si.aerolinea.model.Vuelo;

public interface PasajeroRepository extends JpaRepository<Pasajero, Long> {

}
