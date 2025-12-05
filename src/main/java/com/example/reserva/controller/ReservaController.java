package com.example.reserva.controller;

import com.example.reserva.model.Reserva;
import com.example.reserva.repository.ReservaRepository;
import com.example.reserva.service.ReservaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservas")
public class ReservaController {
    private final ReservaService service;
    private final ReservaRepository repo;

    public ReservaController(ReservaService service, ReservaRepository repo) {
        this.service = service;
        this.repo = repo;
    }

    @GetMapping
    public List<Reserva> all() { return service.listAll(); }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Reserva r) {
        try {
            Reserva saved = service.create(r);
            return ResponseEntity.ok(saved);
        } catch (RuntimeException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Reserva> update(@PathVariable Long id, @RequestBody Reserva r) {
        return repo.findById(id).map(existing -> {
            r.setId(id);
            return ResponseEntity.ok(service.update(r));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
