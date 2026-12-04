package com.si.aerolinea;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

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
import com.si.aerolinea.servicie.ReservaService;

@SpringBootTest
@Transactional
class ReservaRepositoryTests {

    @PersistenceContext
    private EntityManager entityManager;

    @Autowired
    private ReservaService reservaService;

    @Test
    void encuentraEscalasDeMenosDeVeinticuatroHorasEnSQLite() {
        Aeropuerto origen = guardar(new Aeropuerto("AAA", "Aeropuerto A", "Ciudad A", "País"));
        Aeropuerto escala = guardar(new Aeropuerto("BBB", "Aeropuerto B", "Ciudad B", "País"));
        Aeropuerto destino = guardar(new Aeropuerto("CCC", "Aeropuerto C", "Ciudad C", "País"));
        ModeloAvion modelo = guardar(new ModeloAvion("Fabricante", "Modelo de prueba", 10, 6, 1000));
        Avion avion = guardar(new Avion("MATRICULA-1", LocalDate.now(), true, modelo));
        Pasajero pasajero = guardar(new Pasajero("PASAPORTE-1", "Nombre", "Apellido", "País",
                LocalDate.of(1990, 1, 1), "prueba@example.com"));

        LocalDateTime llegada = LocalDateTime.of(2026, 1, 1, 8, 0);
        Vuelo primerTramoValido = guardar(vuelo("AAA", llegada.minusHours(2), llegada, avion, origen, escala));
        Vuelo segundoTramoValido = guardar(vuelo("BBB", llegada.plusHours(23), llegada.plusHours(25),
                avion, escala, destino));
        Reserva escalaValida = guardarReserva("VALID1", pasajero, primerTramoValido, segundoTramoValido);

        Vuelo primerTramoLargo = guardar(vuelo("CCC", llegada.minusHours(2), llegada, avion, origen, escala));
        Vuelo segundoTramoLargo = guardar(vuelo("DDD", llegada.plusHours(25), llegada.plusHours(27),
                avion, escala, destino));
        Reserva escalaDemasiadoLarga = guardarReserva("LARGO1", pasajero, primerTramoLargo, segundoTramoLargo);

        entityManager.flush();
        guardarFechasComoTexto(segundoTramoValido);
        guardarFechasComoTexto(segundoTramoLargo);

        Set<String> localizadores = reservaService.reservasConEscala().stream()
                .map(Reserva::getLocalizador)
                .collect(Collectors.toSet());

        assertEquals(Set.of(escalaValida.getLocalizador()), localizadores);
        assertEquals("LARGO1", escalaDemasiadoLarga.getLocalizador());
    }

    private <T> T guardar(T entidad) {
        entityManager.persist(entidad);
        return entidad;
    }

    private Vuelo vuelo(String prefijo, LocalDateTime salida, LocalDateTime llegada,
            Avion avion, Aeropuerto origen, Aeropuerto destino) {
        return new Vuelo(prefijo + UUID.randomUUID(), salida, llegada, null, avion, origen, destino);
    }

    private Reserva guardarReserva(String localizador, Pasajero pasajero, Vuelo primerTramo, Vuelo segundoTramo) {
        Billete primero = new Billete(null, ClaseBillete.TURISTA, BigDecimal.TEN, false, false, pasajero, primerTramo);
        Billete segundo = new Billete(null, ClaseBillete.TURISTA, BigDecimal.TEN, false, false, pasajero, segundoTramo);
        return guardar(new Reserva(localizador, LocalDateTime.now(), "prueba@example.com", primero, segundo));
    }

    private void guardarFechasComoTexto(Vuelo vuelo) {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        entityManager.createNativeQuery("""
                UPDATE vuelos
                SET salida_programada = :salida, llegada_programada = :llegada
                WHERE id = :id
                """)
                .setParameter("salida", vuelo.getSalidaProgramada().format(formato))
                .setParameter("llegada", vuelo.getLlegadaProgramada().format(formato))
                .setParameter("id", vuelo.getId())
                .executeUpdate();
    }
}
