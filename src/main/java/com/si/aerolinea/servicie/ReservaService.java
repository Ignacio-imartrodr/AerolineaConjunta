package com.si.aerolinea.servicie;

import java.util.List;

import org.springframework.stereotype.Service;

import com.si.aerolinea.model.Reserva;
import com.si.aerolinea.repository.ReservaRepository;

@Service
public class ReservaService {
    private final ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    public List<Reserva> reservasConEscala() {
        return reservaRepository.findReservasConEscala();
    }
}
