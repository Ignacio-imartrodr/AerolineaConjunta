package com.si.aerolinea;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

import com.si.aerolinea.model.Aeropuerto;
import com.si.aerolinea.model.Avion;
import com.si.aerolinea.model.EstadoVuelo;
import com.si.aerolinea.model.ModeloAvion;
import com.si.aerolinea.model.Puesto;
import com.si.aerolinea.model.Tripulante;
import com.si.aerolinea.model.Vuelo;

class VueloTests {

    @Test
    void exigeComandanteYCopilotoAntesDeEmbarcar() {
        Vuelo vuelo = crearVuelo();
        Tripulante comandante = tripulante("COMANDANTE", Puesto.COMANDANTE);
        Tripulante copiloto = tripulante("COPILOTO", Puesto.COPILOTO);

        assertThrows(IllegalArgumentException.class, () -> vuelo.setEstado(EstadoVuelo.EMBARCANDO));

        vuelo.addTripulante(comandante, copiloto);
        vuelo.setEstado(EstadoVuelo.EMBARCANDO);

        assertEquals(EstadoVuelo.EMBARCANDO, vuelo.getEstado());
    }

    @Test
    void validaTodosLosTripulantesAntesDeModificarLaColeccion() {
        Vuelo vuelo = crearVuelo();
        Tripulante comandante = tripulante("COMANDANTE", Puesto.COMANDANTE);

        assertThrows(IllegalArgumentException.class, () -> vuelo.addTripulante(comandante, null));
        assertEquals(0, vuelo.getTripulantes().size());

        assertThrows(IllegalArgumentException.class, () -> vuelo.removeTripulante(comandante, null));
        assertEquals(0, vuelo.getTripulantes().size());
    }

    @Test
    void bloqueaCambiosDeTripulacionTrasIniciarEmbarque() {
        Vuelo vuelo = crearVuelo();
        Tripulante comandante = tripulante("COMANDANTE", Puesto.COMANDANTE);
        Tripulante copiloto = tripulante("COPILOTO", Puesto.COPILOTO);
        vuelo.addTripulante(comandante, copiloto);
        vuelo.setEstado(EstadoVuelo.EMBARCANDO);

        assertThrows(UnsupportedOperationException.class, () -> vuelo.getTripulantes().clear());
        assertThrows(IllegalStateException.class,
                () -> vuelo.addTripulante(tripulante("AUXILIAR", Puesto.AUXILIAR)));
    }

    private Vuelo crearVuelo() {
        ModeloAvion modelo = new ModeloAvion("Fabricante", "Modelo", 10, 6, 1000);
        Avion avion = new Avion("MATRICULA", null, true, modelo);
        return new Vuelo("AC100", LocalDateTime.now(), LocalDateTime.now().plusHours(2), null, avion,
                new Aeropuerto("MAD", "Barajas", "Madrid", "España"),
                new Aeropuerto("BCN", "El Prat", "Barcelona", "España"));
    }

    private Tripulante tripulante(String codigo, Puesto puesto) {
        return new Tripulante(codigo, codigo, "Prueba", puesto);
    }
}
