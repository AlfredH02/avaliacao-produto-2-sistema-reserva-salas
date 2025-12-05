package com.example.reserva.controller;

import com.example.reserva.model.Sala;
import com.example.reserva.repository.SalaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salas")
public class SalaController {
    private final SalaRepository repo;

    public SalaController(SalaRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Sala> all() { return repo.findAll(); }

    @PostMapping
    public Sala create(@RequestBody Sala s) { return repo.save(s); }

    @PutMapping("/{id}")
    public ResponseEntity<Sala> update(@PathVariable Long id, @RequestBody Sala s) {
        return repo.findById(id).map(existing -> {
            existing.setNome(s.getNome());
            existing.setCapacidade(s.getCapacidade());
            existing.setLocalizacao(s.getLocalizacao());
            repo.save(existing);
            return ResponseEntity.ok(existing);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { repo.deleteById(id); }
}
