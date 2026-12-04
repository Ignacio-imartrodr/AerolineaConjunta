package com.si.aerolinea.servicie;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.si.aerolinea.model.Billete;
import com.si.aerolinea.model.Pasajero;
import com.si.aerolinea.model.Vuelo;
import com.si.aerolinea.repository.BilleteRepository;
import com.si.aerolinea.repository.VueloRepository;

@Service
public class PasajeroService {
    private final VueloRepository vueloRepository;
    private final BilleteRepository billeteRepository;

    public PasajeroService(BilleteRepository billeteRepository, VueloRepository vueloRepository) {
        this.vueloRepository = vueloRepository;
        this.billeteRepository = billeteRepository;
    }

    public Map<Pasajero, Integer> pasajerosFrecuentes(int umbralExclusivo, Long aeropuertoDestinoId) {
        if (umbralExclusivo < 0) {
            throw new IllegalArgumentException("El umbral no puede ser negativo");
        }
        if (aeropuertoDestinoId == null) {
            throw new IllegalArgumentException("El id del aeropuerto no puede ser null");
        }

        LocalDateTime ahora = LocalDateTime.now();
        LocalDateTime desde = ahora.minusYears(1);

        Map<Long, Integer> vuelosPorPasajero = new HashMap<>();
        Map<Long, Pasajero> pasajerosPorId = new HashMap<>();

        List<Vuelo> vuelos = vueloRepository.findByDestinoId(aeropuertoDestinoId);
        for (Vuelo vuelo : vuelos) {
            LocalDateTime llegada = vuelo.getLlegadaProgramada();
            if (llegada.isBefore(desde) || llegada.isAfter(ahora)) {
                continue;
            }

            for (Billete billete : billeteRepository.findByVueloId(vuelo.getId())) {
                Pasajero pasajero = billete.getPasajero();
                Long pasajeroId = pasajero.getId();

                pasajerosPorId.putIfAbsent(pasajeroId, pasajero);
                vuelosPorPasajero.merge(pasajeroId, 1, Integer::sum);
            }
        }

        Map<Pasajero, Integer> frecuentes = new HashMap<>();
        for (Map.Entry<Long, Integer> entrada : vuelosPorPasajero.entrySet()) {
            if (entrada.getValue() > umbralExclusivo) {
                Pasajero pasajero = pasajerosPorId.get(entrada.getKey());
                if (pasajero == null) {
                    throw new IllegalStateException("No se encontró el pasajero contado");
                }
                frecuentes.put(pasajero, entrada.getValue());
            }
        }

        return frecuentes;
    }
}
