package com.si.aerolinea.repository;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.si.aerolinea.model.Aeropuerto;
import com.si.aerolinea.model.Vuelo;

public interface VueloRepository extends JpaRepository<Vuelo, Long> {

    @EntityGraph(attributePaths = { "aeropuertoOrigen", "aeropuertoDestino" })
    @Query("SELECT v FROM Vuelo v WHERE v.aeropuertoOrigen.id = :origen_id AND v.aeropuertoDestino.id = :destino_id")
    public List<Vuelo> vueloCiudades(@Param("origen_id") Long aeropuertoOrigen, @Param("destino_id") Long aeropuertoDestino);

}
