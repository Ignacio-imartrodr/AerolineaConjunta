package com.si.aerolinea.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.si.aerolinea.model.Billete;
import com.si.aerolinea.model.Vuelo;


public interface BilleteRepository extends JpaRepository<Billete, Long> {
    
    List<Billete> findByVueloId(@Param("vuelo_id") Long vueloId);
    @EntityGraph(attributePaths = { "pasajero" })
    @Query("SELECT b FROM Billete b WHERE b.pasajero.id = :pasajero_id")
    List<Billete> findByPasajeroId(@Param("pasajero_id") Long pasajeroId);

    @Query("SELECT b FROM Billete b WHERE b.vuelo.id = :vuelo_id AND UPPER(b.asiento) = UPPER(:asiento)")
    Optional<Billete> findByVueloIdAndAsiento(@Param("vuelo_id") Long vueloId, @Param("asiento") String asiento);

}