package com.si.aerolinea.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.si.aerolinea.model.Reserva;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    // IA
    @Query(value = """
        WITH conexiones AS (
            SELECT r.id AS reserva_id,
                CASE WHEN typeof(v1.llegada_programada) IN ('integer', 'real')
                    THEN julianday(v1.llegada_programada / 1000.0, 'unixepoch', 'localtime')
                    ELSE julianday(v1.llegada_programada)
                END AS llegada_juliana,
                CASE WHEN typeof(v2.salida_programada) IN ('integer', 'real')
                    THEN julianday(v2.salida_programada / 1000.0, 'unixepoch', 'localtime')
                    ELSE julianday(v2.salida_programada)
                END AS salida_juliana
            FROM reservas r
            JOIN billetes b1 ON b1.reserva_id = r.id
            JOIN billetes b2 ON b2.reserva_id = r.id
            JOIN vuelos v1 ON v1.id = b1.vuelo_id
            JOIN vuelos v2 ON v2.id = b2.vuelo_id
            WHERE b1.id <> b2.id
            AND b1.pasajero_id = b2.pasajero_id
            AND v1.destino_id = v2.origen_id
        )
        SELECT DISTINCT r.*
        FROM reservas r
        JOIN conexiones c ON c.reserva_id = r.id
        WHERE c.salida_juliana > c.llegada_juliana
        AND c.salida_juliana - c.llegada_juliana < 1""",
        nativeQuery = true)
    List<Reserva> findReservasConEscala();
}
