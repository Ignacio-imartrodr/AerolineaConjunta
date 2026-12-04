package com.si.aerolinea.servicie;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.si.aerolinea.model.ModeloAvion;
import com.si.aerolinea.model.Vuelo;
import com.si.aerolinea.repository.BilleteRepository;
import com.si.aerolinea.repository.VueloRepository;

@Service
public class VueloService {
    private final BilleteRepository billeteRepository;
    private final VueloRepository vueloRepository;

    public VueloService(BilleteRepository billeteRepository, VueloRepository vueloRepository) {
        this.billeteRepository = billeteRepository;
        this.vueloRepository = vueloRepository;
    }

    public double porcentajeOcupacion(Long idVuelo) {
        if (idVuelo == null) {
            throw new IllegalArgumentException("El id del vuelo no puede ser null");
        }

        Vuelo vuelo = vueloRepository.findById(idVuelo).orElseThrow(() -> new IllegalArgumentException("No existe el vuelo"));

        if (vuelo.getAvion() == null || vuelo.getAvion().getModelo() == null) {
            throw new IllegalArgumentException("El vuelo debe tener avión y modelo asignados");
        }

        ModeloAvion modelo = vuelo.getAvion().getModelo();
        Integer filas = modelo.getNumFilas();
        Integer asientosPorFila = modelo.getAsientosPorFila();

        if (filas == null || filas <= 0 || asientosPorFila == null || asientosPorFila <= 0) {
            throw new IllegalArgumentException("La capacidad del modelo debe ser positiva");
        }

        int capacidad = filas * asientosPorFila;
        int vendidos = billeteRepository.findByVueloId(idVuelo).size();

        return vendidos * 100.0 / capacidad;
    }

    public List<Vuelo> vuelosDeMananaEntreCiudades(String ciudadOrigen, String ciudadDestino) {
        LocalDate manana = LocalDate.now().plusDays(1);

        return vueloRepository.findByCiudades(ciudadOrigen, ciudadDestino, manana.atStartOfDay(), manana.plusDays(1).atStartOfDay());
    }
}
