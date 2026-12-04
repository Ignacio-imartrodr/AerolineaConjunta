package com.si.aerolinea;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.stream.Collectors;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.si.aerolinea.model.Aeropuerto;
import com.si.aerolinea.model.Avion;
import com.si.aerolinea.model.ModeloAvion;
import com.si.aerolinea.model.Vuelo;
import com.si.aerolinea.repository.VueloRepository;

@SpringBootTest
@Transactional
class VueloRepositoryTests {

    @PersistenceContext
    private EntityManager entityManager;

    @Autowired
    private VueloRepository vueloRepository;

    @Test
    void filtraCiudadesYLimitesDelIntervaloYConsultaPorAeropuerto() {
        Aeropuerto madrid = guardar(new Aeropuerto("MAD", "Barajas", "Madrid", "España"));
        Aeropuerto barcelona = guardar(new Aeropuerto("BCN", "El Prat", "Barcelona", "España"));
        Aeropuerto londres = guardar(new Aeropuerto("LHR", "Heathrow", "Londres", "Reino Unido"));
        ModeloAvion modelo = guardar(new ModeloAvion("Fabricante", "Modelo vuelo", 10, 6, 1000));
        Avion avion = guardar(new Avion("MATRICULA-V", LocalDate.now(), true, modelo));

        LocalDate manana = LocalDate.now().plusDays(1);
        LocalDateTime inicio = manana.atStartOfDay();
        LocalDateTime fin = manana.plusDays(1).atStartOfDay();
        Vuelo dentro = guardar(vuelo("DENTRO", inicio, avion, madrid, barcelona));
        Vuelo limiteFinal = guardar(vuelo("LIMITE", fin, avion, madrid, barcelona));
        guardar(vuelo("OTRA-RUTA", inicio.plusHours(1), avion, londres, barcelona));

        entityManager.flush();

        Set<String> codigos = vueloRepository.findByCiudades("madrid", "BARCELONA", inicio, fin).stream()
                .map(Vuelo::getCodigoVuelo)
                .collect(Collectors.toSet());

        assertEquals(Set.of(dentro.getCodigoVuelo()), codigos);
        assertEquals(2, vueloRepository.findByOrigenId(madrid.getId()).size());
        assertEquals(3, vueloRepository.findByDestinoId(barcelona.getId()).size());
    }

    private <T> T guardar(T entidad) {
        entityManager.persist(entidad);
        return entidad;
    }

    private Vuelo vuelo(String codigo, LocalDateTime salida, Avion avion, Aeropuerto origen, Aeropuerto destino) {
        return new Vuelo(codigo, salida, salida.plusHours(2), null, avion, origen, destino);
    }
}
