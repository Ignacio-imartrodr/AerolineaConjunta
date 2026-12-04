package com.si.aerolinea;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

import com.si.aerolinea.model.Aeropuerto;
import com.si.aerolinea.model.Avion;
import com.si.aerolinea.model.Billete;
import com.si.aerolinea.model.ClaseBillete;
import com.si.aerolinea.model.ModeloAvion;
import com.si.aerolinea.model.Pasajero;
import com.si.aerolinea.model.Reserva;
import com.si.aerolinea.model.Vuelo;

class AerolineaApplicationTests {

    @Test
    void billeteRelacionaReservaPasajeroYVuelo() {
        Pasajero pasajero = crearPasajero();
        Vuelo vuelo = crearVuelo();
        Billete billete = crearBillete(null, pasajero, vuelo);
        Reserva reserva = new Reserva("ABC123", LocalDateTime.of(2026, 1, 1, 8, 0),
                "contacto@example.com", billete);

        assertSame(reserva, billete.getReserva());
        assertSame(pasajero, billete.getPasajero());
        assertSame(vuelo, billete.getVuelo());
        assertEquals(1, reserva.getBilletes().size());
        assertEquals(new BigDecimal("125.50"), reserva.getImporteTotal());
    }

    @Test
    void relacionTernariaRechazaComponentesNulos() {
        Pasajero pasajero = crearPasajero();
        Vuelo vuelo = crearVuelo();

        assertThrows(IllegalArgumentException.class,
                () -> crearBillete("1A", null, vuelo));

        assertThrows(IllegalArgumentException.class,
                () -> crearBillete("1A", pasajero, null));

        assertThrows(IllegalArgumentException.class,
                () -> new Reserva(
                        "ABC123",
                        LocalDateTime.of(2026, 1, 1, 8, 0),
                        "contacto@example.com",
                        (Billete[]) null));
    }

    @Test
    void rechazaElMismoAsientoEnDosBilletesDelMismoVuelo() {
        Vuelo vuelo = crearVuelo();
        Pasajero pasajeroUno = crearPasajero();
        Pasajero pasajeroDos = new Pasajero("PAS456", "Luis", "Prueba", "España",
                LocalDate.of(1992, 2, 2), "luis@example.com");

        Billete billeteUno = crearBillete("1A", pasajeroUno, vuelo);
        Billete billeteDos = crearBillete("1A", pasajeroDos, vuelo);

        assertThrows(IllegalArgumentException.class,
                () -> new Reserva("ABC123",
                        LocalDateTime.of(2026, 1, 1, 8, 0),
                        "contacto@example.com",
                        billeteUno, billeteDos));
    }

    @Test
    void rechazaDosBilletesDelMismoPasajeroEnElMismoVueloAunqueCambieElAsiento() {
        Vuelo vuelo = crearVuelo();
        Pasajero pasajero = crearPasajero();

        Billete billeteUno = crearBillete("1A", pasajero, vuelo);
        Billete billeteDos = crearBillete("1B", pasajero, vuelo);

        assertThrows(IllegalArgumentException.class,
                () -> new Reserva("ABC123",
                        LocalDateTime.of(2026, 1, 1, 8, 0),
                        "contacto@example.com",
                        billeteUno, billeteDos));
    }

    @Test
    void billeteYReservaRequierenSusRelaciones() {
        Pasajero pasajero = crearPasajero();
        Vuelo vuelo = crearVuelo();

        assertThrows(IllegalArgumentException.class,
                () -> crearBillete(null, null, vuelo));
        assertThrows(IllegalArgumentException.class,
                () -> crearBillete(null, pasajero, null));
        assertThrows(IllegalArgumentException.class,
                () -> new Reserva("ABC123", LocalDateTime.of(2026, 1, 1, 8, 0), "contacto@example.com"));

        Billete billete = crearBillete(null, pasajero, vuelo);
        new Reserva("ABC123", LocalDateTime.of(2026, 1, 1, 8, 0), "contacto@example.com", billete);
        assertThrows(IllegalArgumentException.class,
                () -> new Reserva("DEF456", LocalDateTime.of(2026, 1, 1, 9, 0), "contacto@example.com", billete));
    }

    @Test
    void aceptaAsientoNuloYValidaLosLimitesDeLaCabina() {
        Billete billete = crearBillete(null, crearPasajero(), crearVuelo());

        assertNull(billete.getAsiento());
        billete.setAsiento(" 01a ");
        assertEquals("1A", billete.getAsiento());
        billete.setAsiento("10F");
        assertEquals("10F", billete.getAsiento());

        assertThrows(IllegalArgumentException.class, () -> billete.setAsiento("0A"));
        assertThrows(IllegalArgumentException.class, () -> billete.setAsiento("11A"));
        assertThrows(IllegalArgumentException.class, () -> billete.setAsiento("10G"));
    }

    @Test
    void vueloRechazaElMismoAeropuertoComoOrigenYDestino() {
        Aeropuerto origen = new Aeropuerto("MAD", "Barajas", "Madrid", "España");
        Aeropuerto mismoAeropuerto = new Aeropuerto("MAD", "Otro nombre", "Madrid", "España");

        assertThrows(IllegalArgumentException.class,
                () -> crearVuelo(origen, mismoAeropuerto));
        assertNotNull(crearVuelo(origen, new Aeropuerto("BCN", "El Prat", "Barcelona", "España")));
    }

    private Billete crearBillete(String asiento, Pasajero pasajero, Vuelo vuelo) {
        return new Billete(asiento, ClaseBillete.TURISTA, new BigDecimal("125.50"),
                false, false, pasajero, vuelo);
    }

    private Pasajero crearPasajero() {
        return new Pasajero("PAS123", "Ana", "Prueba", "España",
                LocalDate.of(1990, 1, 1), "ana@example.com");
    }

    private Vuelo crearVuelo() {
        return crearVuelo(new Aeropuerto("MAD", "Barajas", "Madrid", "España"),
                new Aeropuerto("BCN", "El Prat", "Barcelona", "España"));
    }

    private Vuelo crearVuelo(Aeropuerto origen, Aeropuerto destino) {
        ModeloAvion modelo = new ModeloAvion("Fabricante", "Modelo de prueba", 10, 6, 1000);
        Avion avion = new Avion("MATRICULA-TEST", LocalDate.of(2020, 1, 1), true, modelo);
        LocalDateTime salida = LocalDateTime.of(2026, 1, 1, 8, 0);

        return new Vuelo("AC100", salida, salida.plusHours(2), null, avion, origen, destino);
    }
}
