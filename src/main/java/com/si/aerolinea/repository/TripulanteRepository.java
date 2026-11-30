package com.si.aerolinea.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.si.aerolinea.model.Tripulante;
import com.si.aerolinea.model.Vuelo;

public interface TripulanteRepository extends JpaRepository<Tripulante, Long> {

}
