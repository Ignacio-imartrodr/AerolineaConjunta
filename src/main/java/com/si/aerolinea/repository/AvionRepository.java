package com.si.aerolinea.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.si.aerolinea.model.Avion;

public interface AvionRepository extends JpaRepository<Avion, Long> {

}
