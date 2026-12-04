package com.si.aerolinea;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.si.aerolinea.model.Aeropuerto;
import com.si.aerolinea.model.Avion;
import com.si.aerolinea.model.Billete;
import com.si.aerolinea.model.ClaseBillete;
import com.si.aerolinea.model.ModeloAvion;
import com.si.aerolinea.model.Pasajero;
import com.si.aerolinea.model.Reserva;
import com.si.aerolinea.model.Vuelo;
import com.si.aerolinea.repository.BilleteRepository;

@SpringBootTest
@Transactional
class BilleteRepositoryTests {

    @PersistenceContext
    private EntityManager entityManager;

    @Autowired
    private BilleteRepository billeteRepository;

    @Test
    void consultaBilletesPorVueloPasajeroYAsiento() {
        Aeropuerto origen = guardar(new Aeropuerto("AAA", "Aeropuerto A", "Ciudad A", "País"));
        Aeropuerto destino = guardar(new Aeropuerto("BBB", "Aeropuerto B", "Ciudad B", "País"));
        ModeloAvion modelo = guardar(new ModeloAvion("Fabricante", "Modelo billete", 10, 6, 1000));
        Avion avion = guardar(new Avion("MATRICULA-B", LocalDate.now(), true, modelo));
        Vuelo vuelo = guardar(new Vuelo("BILLETE-1", LocalDateTime.now(), LocalDateTime.now().plusHours(2),
                null, avion, origen, destino));
        Pasajero pasajero = guardar(new Pasajero("PASAPORTE-B", "Nombre", "Apellido", "País",
                LocalDate.of(1990, 1, 1), "billete@example.com"));
        Billete billete = new Billete("01a", ClaseBillete.TURISTA, BigDecimal.TEN, false, false, pasajero, vuelo);
        guardar(new Reserva("BIL001", LocalDateTime.now(), "billete@example.com", billete));

        entityManager.flush();

        assertEquals(1, billeteRepository.findByVueloId(vuelo.getId()).size());
        assertEquals(billete.getId(), billeteRepository.findByPasajeroId(pasajero.getId()).get(0).getId());
        assertTrue(billeteRepository.findByVueloIdAndAsiento(vuelo.getId(), "1A")
                .map(encontrado -> encontrado.getId().equals(billete.getId()))
                .orElse(false));
    }

    private <T> T guardar(T entidad) {
        entityManager.persist(entidad);
        return entidad;
    }
}
