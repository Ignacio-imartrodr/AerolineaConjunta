package com.si.aerolinea.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.si.aerolinea.model.Billete;

public interface BilleteRepository extends JpaRepository<Billete, Long> {
    public default boolean aisgnarAsiento(Billete billete, String modelo){
        //TODO terminar
        return false;

        //List<Billete> findByAsiento(String asiento);
    };
}