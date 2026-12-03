package com.si.aerolinea.servicie;

import org.springframework.stereotype.Service;

import com.si.aerolinea.model.ModeloAvion;
import com.si.aerolinea.model.Vuelo;
import com.si.aerolinea.repository.BilleteRepository;

@Service
public class VueloService {
    private final BilleteRepository billeteRepository;

    public VueloService(BilleteRepository billeteRepository) {
        this.billeteRepository = billeteRepository;
    }

    public double porcentajeOcupacion(Vuelo vuelo) {
       
        int cantidadVendida = billeteRepository.findByVueloId(vuelo.getId()).size();
        if (cantidadVendida == 0) {
            return 0.;
        }
        ModeloAvion modelo = vuelo.getAvion().getModelo();
        double cantTotal = modelo.getAsientosPorFila()*modelo.getNumFilas();
        double porcentajeOcupacion = (cantidadVendida/cantTotal) * 100;

        return porcentajeOcupacion;
    }
}
