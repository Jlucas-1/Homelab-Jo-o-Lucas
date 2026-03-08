package com.dev.dashboard.controller;

import com.dev.dashboard.model.Filme;
import com.dev.dashboard.repository.FilmeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/filmes")
@CrossOrigin(origins = "*")
public class FilmeController {

    private final FilmeRepository repository;

    public FilmeController(FilmeRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Filme> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Filme criar(@RequestBody Filme filme) {
        return repository.save(filme);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Filme> atualizar(@PathVariable Long id, @RequestBody Filme dados) {
        return repository.findById(id)
                .map(f -> {
                    f.setTitulo(dados.getTitulo());
                    f.setGenero(dados.getGenero());
                    f.setPlataforma(dados.getPlataforma());
                    f.setStatus(dados.getStatus());
                    f.setNota(dados.getNota());
                    f.setObservacoes(dados.getObservacoes());
                    return ResponseEntity.ok(repository.save(f));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
