package com.si.aerolinea;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import com.si.aerolinea.model.Aeropuerto;

class AeropuertoTests {

    // IA: pruebas generadas y verificadas para esta entrada.
    @Test
    void normalizaCodigoDeAeropuertoAlAsignarlo() {
        Aeropuerto aeropuerto = new Aeropuerto("MAD", "Barajas", "Madrid", "España");
        aeropuerto.setCodigolata("  mad ");

        assertEquals("MAD", aeropuerto.getCodigolata());
    }

    @Test
    void rechazaCodigoDeAeropuertoNulo() {
        Aeropuerto aeropuerto = new Aeropuerto("MAD", "Barajas", "Madrid", "España");

        assertThrows(IllegalArgumentException.class, () -> aeropuerto.setCodigolata(null));
    }
}
