package com.si.aerolinea;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;

import com.si.aerolinea.model.Aeropuerto;
import com.si.aerolinea.model.Avion;
import com.si.aerolinea.model.Billete;
import com.si.aerolinea.model.ClaseBillete;
import com.si.aerolinea.model.ModeloAvion;
import com.si.aerolinea.model.Pasajero;
import com.si.aerolinea.model.Reserva;
import com.si.aerolinea.model.Vuelo;

@SpringBootTest
@Transactional
class BilleteUniqueConstraintsTests {

    private static final String INSERT_BILLETE = """
            INSERT INTO billetes
                (asiento, clase, embarcado, facturado, pasajero_id, precio, reserva_id, vuelo_id)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            """;

    @PersistenceContext
    private EntityManager entityManager;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void rechazaElMismoAsientoEnDosBilletesDelMismoVuelo() {
        Fixture fixture = crearFixture();

        assertUniqueConstraint(
                "billetes.vuelo_id, billetes.asiento",
                () -> insertarBillete(fixture, fixture.otroPasajeroId(), fixture.vueloId(), "1A"));
    }

    @Test
    void rechazaDosBilletesDelMismoPasajeroEnElMismoVueloAunqueCambieAsiento() {
        Fixture fixture = crearFixture();

        assertUniqueConstraint(
                "billetes.vuelo_id, billetes.pasajero_id",
                () -> insertarBillete(fixture, fixture.pasajeroId(), fixture.vueloId(), "1B"));
    }

    @Test
    void permiteRepetirAsientoEnVuelosDistintos() {
        Fixture fixture = crearFixture();

        int insertados = insertarBillete(fixture, fixture.otroPasajeroId(), fixture.otroVueloId(), "1A");

        assertEquals(1, insertados);
    }

    @Test
    void permiteVariosBilletesSinAsientoEnElMismoVuelo() {
        Fixture fixture = crearFixture();

        insertarBillete(fixture, fixture.otroPasajeroId(), fixture.vueloId(), null);
        insertarBillete(fixture, fixture.tercerPasajeroId(), fixture.vueloId(), null);

        Integer sinAsiento = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM billetes WHERE vuelo_id = ? AND asiento IS NULL",
                Integer.class,
                fixture.vueloId());
        assertEquals(2, sinAsiento);
    }

    private Fixture crearFixture() {
        Aeropuerto origen = guardar(new Aeropuerto("AAA", "Aeropuerto A", "Ciudad A", "País"));
        Aeropuerto destino = guardar(new Aeropuerto("BBB", "Aeropuerto B", "Ciudad B", "País"));
        ModeloAvion modelo = guardar(new ModeloAvion("Fabricante", "Modelo unique", 10, 6, 1000));
        Avion avion = guardar(new Avion("MATRICULA-U", LocalDate.of(2020, 1, 1), true, modelo));
        LocalDateTime salida = LocalDateTime.of(2026, 1, 1, 8, 0);
        Vuelo vuelo = guardar(new Vuelo("UNIQUE-1", salida, salida.plusHours(2), null, avion, origen, destino));
        Vuelo otroVuelo = guardar(
                new Vuelo("UNIQUE-2", salida.plusDays(1), salida.plusDays(1).plusHours(2), null, avion, origen, destino));
        Pasajero pasajero = guardar(new Pasajero("PAS-U1", "Uno", "Prueba", "País",
                LocalDate.of(1990, 1, 1), "uno@example.com"));
        Pasajero otroPasajero = guardar(new Pasajero("PAS-U2", "Dos", "Prueba", "País",
                LocalDate.of(1991, 1, 1), "dos@example.com"));
        Pasajero tercerPasajero = guardar(new Pasajero("PAS-U3", "Tres", "Prueba", "País",
                LocalDate.of(1992, 1, 1), "tres@example.com"));

        Billete billete = new Billete("1A", ClaseBillete.TURISTA, BigDecimal.TEN,
                false, false, pasajero, vuelo);
        Reserva reserva = guardar(new Reserva("UNIQ01", salida.minusDays(1), "contacto@example.com", billete));
        entityManager.flush();

        return new Fixture(reserva.getId(), vuelo.getId(), otroVuelo.getId(),
                pasajero.getId(), otroPasajero.getId(), tercerPasajero.getId());
    }

    private int insertarBillete(Fixture fixture, Long pasajeroId, Long vueloId, String asiento) {
        return jdbcTemplate.update(INSERT_BILLETE,
                asiento, ClaseBillete.TURISTA.name(), false, false, pasajeroId,
                BigDecimal.TEN, fixture.reservaId(), vueloId);
    }

    private void assertUniqueConstraint(String columnas, Executable intento) {
        DataAccessException error = assertThrows(DataAccessException.class, intento);
        Throwable causa = error;
        while (causa != null) {
            if (causa.getMessage() != null && causa.getMessage().contains(columnas)) {
                return;
            }
            causa = causa.getCause();
        }
        fail("La excepción no identifica la restricción esperada: " + error);
    }

    private <T> T guardar(T entidad) {
        entityManager.persist(entidad);
        return entidad;
    }

    private record Fixture(Long reservaId, Long vueloId, Long otroVueloId,
            Long pasajeroId, Long otroPasajeroId, Long tercerPasajeroId) {
    }
}
