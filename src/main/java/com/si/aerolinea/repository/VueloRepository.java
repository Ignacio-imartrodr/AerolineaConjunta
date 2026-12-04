package com.si.aerolinea.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.si.aerolinea.model.Vuelo;

public interface VueloRepository extends JpaRepository<Vuelo, Long> {
    // IA
    @EntityGraph(attributePaths = { "aeropuertoOrigen", "aeropuertoDestino" })
    @Query("""
        SELECT v FROM Vuelo v
        JOIN v.aeropuertoOrigen o JOIN v.aeropuertoDestino d
        WHERE UPPER(o.ciudad) = UPPER(:ciudad_origen)
        AND UPPER(d.ciudad) = UPPER(:ciudad_destino)
        AND v.salidaProgramada >= :inicio
        AND v.salidaProgramada < :fin""")
    public List<Vuelo> findByCiudades(
        @Param("ciudad_origen") String ciudadOrigen,
        @Param("ciudad_destino") String ciudadDestino,
        @Param("inicio") LocalDateTime inicio,
        @Param("fin") LocalDateTime fin);

    @EntityGraph(attributePaths = { "aeropuertoOrigen" })
    @Query("SELECT v FROM Vuelo v WHERE v.aeropuertoOrigen.id = :origen_id")
    public List<Vuelo> findByOrigenId(@Param("origen_id") Long aeropuertoOrigen);

    @EntityGraph(attributePaths = { "aeropuertoDestino" })
    @Query("SELECT v FROM Vuelo v WHERE v.aeropuertoDestino.id = :destino_id")
    public List<Vuelo> findByDestinoId(@Param("destino_id") Long aeropuertoOrigen);
}
