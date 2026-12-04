package com.si.aerolinea;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.sql.SQLException;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.dao.DataIntegrityViolationException;

import com.si.aerolinea.model.Billete;
import com.si.aerolinea.model.Vuelo;
import com.si.aerolinea.repository.BilleteRepository;
import com.si.aerolinea.servicie.BilleteService;

class BilleteServiceTests {

    @Test
    void devuelveFalseSiElAsientoNormalizadoYaEstaOcupado() {
        BilleteRepository repository = mock(BilleteRepository.class);
        BilleteService service = new BilleteService(repository);
        Billete billete = mock(Billete.class);
        Billete ocupante = mock(Billete.class);
        Vuelo vuelo = mock(Vuelo.class);

        when(repository.findById(1L)).thenReturn(Optional.of(billete));
        when(billete.getVuelo()).thenReturn(vuelo);
        when(vuelo.getId()).thenReturn(10L);
        when(billete.getId()).thenReturn(1L);
        when(repository.findByVueloIdAndAsiento(10L, "1A")).thenReturn(Optional.of(ocupante));
        when(ocupante.getId()).thenReturn(2L);

        assertFalse(service.asignarAsiento(1L, " 01a "));
        verify(repository, never()).saveAndFlush(billete);
    }

    @Test
    void convierteSoloLaColisionUnicaDeAsientoEnFalse() {
        BilleteRepository repository = mock(BilleteRepository.class);
        BilleteService service = new BilleteService(repository);
        Billete billete = mock(Billete.class);
        Vuelo vuelo = mock(Vuelo.class);
        DataIntegrityViolationException conflicto = new DataIntegrityViolationException(
                "Restricción única",
                new SQLException("UNIQUE constraint failed: billetes.vuelo_id, billetes.asiento"));

        when(repository.findById(1L)).thenReturn(Optional.of(billete));
        when(billete.getVuelo()).thenReturn(vuelo);
        when(vuelo.getId()).thenReturn(10L);
        when(repository.findByVueloIdAndAsiento(10L, "1A")).thenReturn(Optional.empty());
        doThrow(conflicto).when(repository).saveAndFlush(billete);

        assertFalse(service.asignarAsiento(1L, "1A"));
    }

    @Test
    void vuelveALanzarErroresDeIntegridadQueNoSeanDeAsiento() {
        BilleteRepository repository = mock(BilleteRepository.class);
        BilleteService service = new BilleteService(repository);
        Billete billete = mock(Billete.class);
        Vuelo vuelo = mock(Vuelo.class);
        DataIntegrityViolationException error = new DataIntegrityViolationException("Otra restricción");

        when(repository.findById(1L)).thenReturn(Optional.of(billete));
        when(billete.getVuelo()).thenReturn(vuelo);
        when(vuelo.getId()).thenReturn(10L);
        when(repository.findByVueloIdAndAsiento(10L, "1A")).thenReturn(Optional.empty());
        doThrow(error).when(repository).saveAndFlush(billete);

        assertSame(error, assertThrows(DataIntegrityViolationException.class,
                () -> service.asignarAsiento(1L, "1A")));
    }
}
