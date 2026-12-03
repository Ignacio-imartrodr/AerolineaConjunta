package com.si.aerolinea.repository;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.si.aerolinea.model.Billete;
import com.si.aerolinea.model.Vuelo;
import java.util.Set;
import com.si.aerolinea.model.Equipaje;


public interface BilleteRepository extends JpaRepository<Billete, Long> {
    public default boolean aisgnarAsiento(Billete billete, String asiento) {
        // TODO terminar
        if (billete == null || asiento == null) {
            return false;
        }

        List<Billete> billetes = findByAsiento(asiento);
        for (Billete b : billetes) {
            if (b.getAsiento().equalsIgnoreCase(asiento)) {
                return false;
            }
        }

        
        return false;
    };
    
	@EntityGraph(attributePaths = { "vuelo.id" })
    @Query("SELECT b FROM Billete b WHERE b.vuelo.id = :vuelo_id")
    List<Billete> findByVueloId(@Param("vuelo_id") Long vueloId);
    List<Billete> findByAsiento(String asiento);
}