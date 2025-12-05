package com.example.reserva.service;

import com.example.reserva.model.Reserva;
import com.example.reserva.repository.ReservaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.List;

@Service
public class ReservaService {
    private final ReservaRepository repo;

    public ReservaService(ReservaRepository repo) {
        this.repo = repo;
    }

    public List<Reserva> listAll() { return repo.findAll(); }

    public Reserva create(Reserva r) {
        List<Reserva> sameDay = repo.findBySalaIdAndData(r.getSalaId(), r.getData());
        for (Reserva ex : sameDay) {
            LocalTime aStart = ex.getHoraInicio();
            LocalTime aEnd = ex.getHoraFim();
            LocalTime bStart = r.getHoraInicio();
            LocalTime bEnd = r.getHoraFim();
            boolean overlap = !(aEnd.compareTo(bStart) <= 0 || aStart.compareTo(bEnd) >= 0);
            if (overlap && "Ativa".equalsIgnoreCase(ex.getStatus())) {
                throw new RuntimeException("Conflito de horário com reserva id=" + ex.getId());
            }
        }
        return repo.save(r);
    }

    public Reserva update(Reserva r) { return repo.save(r); }

    public void delete(Long id) { repo.deleteById(id); }
}
