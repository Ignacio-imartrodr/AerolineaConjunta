package com.si.aerolinea.servicie;

import java.sql.SQLException;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.si.aerolinea.model.Billete;
import com.si.aerolinea.repository.BilleteRepository;

@Service
public class BilleteService {
    private final BilleteRepository billeteRepository;
    public BilleteService(BilleteRepository billeteRepository) {
        this.billeteRepository = billeteRepository;
    }

    public boolean asignarAsiento(Long billeteId, String asiento) {
        if (billeteId == null) {
            throw new IllegalArgumentException("El id del billete no puede ser null");
        }
        if (asiento == null) {
            throw new IllegalArgumentException("El asiento no puede ser null");
        }

        Billete b = billeteRepository.findById(billeteId).orElseThrow(() -> new IllegalArgumentException("No existe un billete con id: " + billeteId));

        asiento = Billete.normalizarAsiento(asiento);

        var ocupado = billeteRepository.findByVueloIdAndAsiento(
                b.getVuelo().getId(), asiento);

        if (ocupado.isPresent() && !ocupado.get().getId().equals(b.getId())) {
            return false;
        }

        b.setAsiento(asiento);
        try {
            billeteRepository.saveAndFlush(b);
        } catch (DataIntegrityViolationException e) {
            if (esConflictoDeAsiento(e)) {
                return false;
            }
            throw e;
        }
        return true;
    }

    private boolean esConflictoDeAsiento(DataIntegrityViolationException exception) {
        Throwable causa = exception;
        while (causa != null) {
            if (causa instanceof SQLException sqlException) {
                String mensaje = sqlException.getMessage();
                if (mensaje != null
                        && mensaje.contains("billetes.vuelo_id, billetes.asiento")) {
                    return true;
                }
            }
            causa = causa.getCause();
        }
        return false;
    }
}
