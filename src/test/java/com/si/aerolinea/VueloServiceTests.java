package com.si.aerolinea;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;

import com.si.aerolinea.model.Avion;
import com.si.aerolinea.model.Billete;
import com.si.aerolinea.model.ModeloAvion;
import com.si.aerolinea.model.Vuelo;
import com.si.aerolinea.repository.BilleteRepository;
import com.si.aerolinea.repository.VueloRepository;
import com.si.aerolinea.servicie.VueloService;

class VueloServiceTests {

    @Test
    void calculaElPorcentajeDeOcupacionConCapacidadDecimal() {
        BilleteRepository billeteRepository = mock(BilleteRepository.class);
        VueloRepository vueloRepository = mock(VueloRepository.class);
        VueloService service = new VueloService(billeteRepository, vueloRepository);
        Vuelo vuelo = mock(Vuelo.class);
        Avion avion = mock(Avion.class);
        ModeloAvion modelo = new ModeloAvion("Fabricante", "Modelo", 2, 4, 1000);

        when(vueloRepository.findById(10L)).thenReturn(Optional.of(vuelo));
        when(vuelo.getAvion()).thenReturn(avion);
        when(avion.getModelo()).thenReturn(modelo);
        when(billeteRepository.findByVueloId(10L)).thenReturn(List.of(
                mock(Billete.class), mock(Billete.class), mock(Billete.class), mock(Billete.class)));

        assertEquals(50.0, service.porcentajeOcupacion(10L), 0.0001);
    }

    @Test
    void consultaVuelosDeMananaConUnIntervaloDeUnDia() {
        BilleteRepository billeteRepository = mock(BilleteRepository.class);
        VueloRepository vueloRepository = mock(VueloRepository.class);
        VueloService service = new VueloService(billeteRepository, vueloRepository);
        LocalDate manana = LocalDate.now().plusDays(1);

        service.vuelosDeMananaEntreCiudades("Madrid", "Barcelona");

        verify(vueloRepository).findByCiudades(
                eq("Madrid"),
                eq("Barcelona"),
                eq(manana.atStartOfDay()),
                eq(manana.plusDays(1).atStartOfDay()));
    }
}
