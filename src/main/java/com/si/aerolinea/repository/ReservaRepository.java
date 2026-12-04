package com.si.aerolinea.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.si.aerolinea.model.Reserva;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    // IA
    @Query("""
        SELECT DISTINCT r FROM Reserva r
        JOIN r.billetes b1 JOIN r.billetes b2
        JOIN b1.vuelo v1 JOIN b2.vuelo v2
        WHERE b1.id <> b2.id
        AND b1.pasajero = b2.pasajero
        AND v1.aeropuertoDestino = v2.aeropuertoOrigen
        AND v2.salidaProgramada > v1.llegadaProgramada
        AND function('julianday', v2.salidaProgramada) - function('julianday', v1.llegadaProgramada) < 1""")
    List<Reserva> findReservasConEscala();
}
