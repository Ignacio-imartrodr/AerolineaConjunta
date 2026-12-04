package com.si.aerolinea;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

import com.si.aerolinea.model.Billete;
import com.si.aerolinea.model.Pasajero;
import com.si.aerolinea.model.Vuelo;
import com.si.aerolinea.repository.BilleteRepository;
import com.si.aerolinea.repository.VueloRepository;
import com.si.aerolinea.servicie.PasajeroService;

class PasajeroServiceTests {

    @Test
    void cuentaVuelosDelUltimoAnoPorIdYAplicaUmbralEstricto() {
        BilleteRepository billeteRepository = mock(BilleteRepository.class);
        VueloRepository vueloRepository = mock(VueloRepository.class);
        PasajeroService service = new PasajeroService(billeteRepository, vueloRepository);

        Pasajero pasajeroFrecuente = pasajero(1L);
        Pasajero mismaPersona = pasajero(1L);
        Pasajero pasajeroEnUmbral = pasajero(2L);
        LocalDateTime llegadaReciente = LocalDateTime.now().minusMonths(2);
        List<Vuelo> vuelos = new ArrayList<>();
        Map<Long, List<Billete>> billetesPorVuelo = new HashMap<>();

        for (long id = 1; id <= 6; id++) {
            agregarVuelo(vuelos, billetesPorVuelo, id, llegadaReciente,
                    id % 2 == 0 ? mismaPersona : pasajeroFrecuente);
        }
        for (long id = 7; id <= 11; id++) {
            agregarVuelo(vuelos, billetesPorVuelo, id, llegadaReciente, pasajeroEnUmbral);
        }
        agregarVuelo(vuelos, billetesPorVuelo, 12, LocalDateTime.now().minusYears(2), pasajeroFrecuente);
        agregarVuelo(vuelos, billetesPorVuelo, 13, LocalDateTime.now().plusDays(1), pasajeroFrecuente);

        when(vueloRepository.findByDestinoId(50L)).thenReturn(vuelos);
        when(billeteRepository.findByVueloId(anyLong()))
                .thenAnswer(invocacion -> billetesPorVuelo.get(invocacion.getArgument(0)));

        Map<Pasajero, Integer> frecuentes = service.pasajerosFrecuentes(5, 50L);

        assertEquals(1, frecuentes.size());
        assertEquals(6, frecuentes.get(pasajeroFrecuente));
    }

    @Test
    void rechazaUmbralNegativoYDestinoNulo() {
        PasajeroService service = new PasajeroService(mock(BilleteRepository.class), mock(VueloRepository.class));

        assertThrows(IllegalArgumentException.class, () -> service.pasajerosFrecuentes(-1, 50L));
        assertThrows(IllegalArgumentException.class, () -> service.pasajerosFrecuentes(5, null));
    }

    private Pasajero pasajero(Long id) {
        Pasajero pasajero = mock(Pasajero.class);
        when(pasajero.getId()).thenReturn(id);
        return pasajero;
    }

    private void agregarVuelo(List<Vuelo> vuelos, Map<Long, List<Billete>> billetesPorVuelo,
            long id, LocalDateTime llegada, Pasajero pasajero) {
        Vuelo vuelo = mock(Vuelo.class);
        when(vuelo.getId()).thenReturn(id);
        when(vuelo.getLlegadaProgramada()).thenReturn(llegada);

        Billete billete = mock(Billete.class);
        when(billete.getPasajero()).thenReturn(pasajero);

        vuelos.add(vuelo);
        billetesPorVuelo.put(id, List.of(billete));
    }
}
