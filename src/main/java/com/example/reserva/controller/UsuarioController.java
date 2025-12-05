package com.example.reserva.controller;

import com.example.reserva.model.Usuario;
import com.example.reserva.repository.UsuarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    private final UsuarioRepository repo;

    public UsuarioController(UsuarioRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Usuario> all() { return repo.findAll(); }

    @PostMapping
    public Usuario create(@RequestBody Usuario u) { return repo.save(u); }

    @PutMapping("/{id}")
    public ResponseEntity<Usuario> update(@PathVariable Long id, @RequestBody Usuario u) {
        return repo.findById(id).map(existing -> {
            existing.setNome(u.getNome());
            existing.setEmail(u.getEmail());
            existing.setSenha(u.getSenha());
            repo.save(existing);
            return ResponseEntity.ok(existing);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { repo.deleteById(id); }
}
