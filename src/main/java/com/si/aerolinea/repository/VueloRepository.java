package com.si.aerolinea.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.si.aerolinea.model.Vuelo;

public interface VueloRepository extends JpaRepository<Vuelo, Long> {

}
